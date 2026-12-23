// Kleiner HTTP-Dienst um Mustang (Apache 2.0, mustangproject.org) für die E-Rechnung-Folgen (n8n 29 und 39).
// POST /ubl mit einer E-Rechnung im Body: ZUGFeRD/Factur-X-PDF, XRechnung in CII oder XRechnung in UBL.
// Antwort ist immer die Rechnung als UBL-XML, so liest n8n alle Formate mit denselben Feldern.
// PDF: eingebettetes XML herauslösen. CII: mit Mustang nach UBL umwandeln. UBL: unverändert zurück.
// POST /ablage (Folge 39) macht daraus ein PDF fürs Archiv: Eine XRechnung wird lesbar dargestellt und die Original-XML
// unverändert als Anhang in das PDF gelegt. Ein ZUGFeRD-PDF enthält beides schon und kommt Byte für Byte zurück.
// Der Dateiname in der Antwort ist „Datum Lieferant Rechnungsnummer.pdf“.
// POST /xml holt die eingebettete XML unverändert wieder aus dem PDF, zum Vergleichen mit dem Original.
// Keine Speicherung: Die Dateien liegen nur während der Anfrage in einem temporären Ordner.
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPathFactory;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentNameDictionary;
import org.apache.pdfbox.pdmodel.PDEmbeddedFilesNameTreeNode;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;
import org.mustangproject.CII.CIIToUBL;
import org.mustangproject.ZUGFeRD.ZUGFeRDImporter;
import org.mustangproject.ZUGFeRD.ZUGFeRDVisualizer;
import org.w3c.dom.Document;

public class Umwandler {
  static final String PROFILE = "urn:fdc:peppol.eu:2017:poacc:billing:01:1.0";
  static final String CUSTOMIZATION = "urn:cen.eu:en16931:2017#compliant#urn:xeinkauf.de:kosit:xrechnung_3.0";

  public static void main(String[] args) throws IOException {
    HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
    server.createContext("/ubl", Umwandler::handle);
    server.createContext("/ablage", Umwandler::ablage);
    server.createContext("/xml", Umwandler::xml);
    server.createContext("/", ex -> send(ex, 200, "text/plain", "E-Rechnung-Umwandler: POST /ubl, /ablage oder /xml mit PDF oder XML\n"));
    server.start();
    System.out.println("E-Rechnung-Umwandler läuft auf Port 8080");
  }

  static void handle(HttpExchange ex) throws IOException {
    if (!"POST".equals(ex.getRequestMethod())) {
      send(ex, 405, "text/plain", "Nur POST\n");
      return;
    }
    byte[] body = ex.getRequestBody().readAllBytes();
    Path dir = Files.createTempDirectory("rechnung");
    try {
      byte[] xml = body;
      if (startsWith(body, "%PDF")) {
        xml = new ZUGFeRDImporter(new ByteArrayInputStream(body)).getRawXML();
        if (xml == null || xml.length == 0) {
          send(ex, 422, "text/plain", "Im PDF steckt keine E-Rechnung (kein ZUGFeRD/Factur-X)\n");
          return;
        }
      }
      String text = new String(xml, StandardCharsets.UTF_8);
      if (text.contains("CrossIndustryInvoice")) {
        Path in = dir.resolve("cii.xml"), out = dir.resolve("ubl.xml");
        Files.write(in, xml);
        new CIIToUBL().convert(in.toFile(), out.toFile(), PROFILE, CUSTOMIZATION);
        xml = Files.readAllBytes(out);
      } else if (!text.contains("urn:oasis:names:specification:ubl:schema:xsd:Invoice-2")) {
        send(ex, 422, "text/plain", "Keine E-Rechnung erkannt (weder UBL noch CII)\n");
        return;
      }
      send(ex, 200, "text/xml; charset=utf-8", xml);
      System.out.println("umgewandelt: " + body.length + " Byte");
    } catch (Exception e) {
      e.printStackTrace();
      send(ex, 422, "text/plain", "Umwandeln fehlgeschlagen: " + e.getMessage() + "\n");
    } finally {
      try (var files = Files.walk(dir)) {
        files.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
      }
    }
  }

  static void ablage(HttpExchange ex) throws IOException {
    if (!"POST".equals(ex.getRequestMethod())) {
      send(ex, 405, "text/plain", "Nur POST\n");
      return;
    }
    byte[] body = ex.getRequestBody().readAllBytes();
    boolean pdf = startsWith(body, "%PDF");
    Path dir = Files.createTempDirectory("rechnung");
    try {
      byte[] xml = pdf ? eingebettet(body) : body;
      if (xml == null || xml.length == 0) {
        send(ex, 422, "text/plain", "Im PDF steckt keine E-Rechnung (kein ZUGFeRD/Factur-X)\n");
        return;
      }
      String name;
      try {
        name = dateiname(xml);
      } catch (Exception e) {
        send(ex, 422, "text/plain", "Keine E-Rechnung erkannt (weder UBL noch CII)\n");
        return;
      }
      byte[] out = body;
      if (!pdf) {
        Path in = dir.resolve("rechnung.xml"), lesbar = dir.resolve("lesbar.pdf");
        Files.write(in, xml);
        new ZUGFeRDVisualizer().toPDF(in.toString(), lesbar.toString(), ZUGFeRDVisualizer.Language.DE);
        out = mitAnhang(Files.readAllBytes(lesbar), xml);
      }
      ex.getResponseHeaders().set("Content-Disposition", "attachment; filename=\"rechnung.pdf\"; filename*=UTF-8''"
          + URLEncoder.encode(name, StandardCharsets.UTF_8).replace("+", "%20"));
      send(ex, 200, "application/pdf", out);
      System.out.println("fürs Archiv: " + body.length + " Byte");
    } catch (Exception e) {
      e.printStackTrace();
      send(ex, 422, "text/plain", "Umwandeln fehlgeschlagen: " + e.getMessage() + "\n");
    } finally {
      try (var files = Files.walk(dir)) {
        files.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
      }
    }
  }

  static void xml(HttpExchange ex) throws IOException {
    byte[] xml = "POST".equals(ex.getRequestMethod()) ? eingebettet(ex.getRequestBody().readAllBytes()) : null;
    if (xml == null || xml.length == 0) send(ex, 422, "text/plain", "Kein PDF mit eingebetteter E-Rechnung\n");
    else send(ex, 200, "text/xml; charset=utf-8", xml);
  }

  // XML aus einem ZUGFeRD-PDF, null bei einem PDF ohne E-Rechnung.
  static byte[] eingebettet(byte[] pdf) {
    try {
      return new ZUGFeRDImporter(new ByteArrayInputStream(pdf)).getRawXML();
    } catch (Exception e) {
      return null;
    }
  }

  static byte[] mitAnhang(byte[] pdf, byte[] xml) throws IOException {
    try (PDDocument doc = Loader.loadPDF(pdf)) {
      PDEmbeddedFile file = new PDEmbeddedFile(doc, new ByteArrayInputStream(xml), COSName.FLATE_DECODE);
      file.setSubtype("text/xml");
      file.setSize(xml.length);
      PDComplexFileSpecification spec = new PDComplexFileSpecification();
      spec.setFile("xrechnung.xml");
      spec.setFileUnicode("xrechnung.xml");
      spec.setFileDescription("Original der E-Rechnung");
      spec.setEmbeddedFile(file);
      spec.setEmbeddedFileUnicode(file);
      PDEmbeddedFilesNameTreeNode tree = new PDEmbeddedFilesNameTreeNode(), leaf = new PDEmbeddedFilesNameTreeNode();
      leaf.setNames(Map.of("xrechnung.xml", spec));
      tree.setKids(List.of(leaf));
      PDDocumentNameDictionary names = new PDDocumentNameDictionary(doc.getDocumentCatalog());
      names.setEmbeddedFiles(tree);
      doc.getDocumentCatalog().setNames(names);
      var out = new java.io.ByteArrayOutputStream();
      doc.save(out);
      return out.toByteArray();
    }
  }

  static String dateiname(byte[] xml) throws Exception {
    var factory = DocumentBuilderFactory.newInstance();
    factory.setNamespaceAware(true);
    // Rechnungen kommen von außen: keine DTD, also auch keine externen Entitäten.
    factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
    Document doc = factory.newDocumentBuilder().parse(new ByteArrayInputStream(xml));
    String nummer, datum, firma;
    if ("CrossIndustryInvoice".equals(doc.getDocumentElement().getLocalName())) {
      nummer = wert(doc, "/*/*[local-name()='ExchangedDocument']/*[local-name()='ID']");
      datum = wert(doc, "/*/*[local-name()='ExchangedDocument']/*[local-name()='IssueDateTime']/*")
          .replaceAll("^(\\d{4})(\\d\\d)(\\d\\d)$", "$1-$2-$3");
      firma = wert(doc, "//*[local-name()='SellerTradeParty']/*[local-name()='Name']");
    } else if ("Invoice".equals(doc.getDocumentElement().getLocalName())) {
      nummer = wert(doc, "/*/*[local-name()='ID']");
      datum = wert(doc, "/*/*[local-name()='IssueDate']");
      firma = wert(doc, "//*[local-name()='AccountingSupplierParty']//*[local-name()='RegistrationName']");
    } else {
      throw new IOException("unbekanntes XML");
    }
    if (nummer.isEmpty()) throw new IOException("ohne Rechnungsnummer");
    return (datum + " " + firma + " " + nummer).replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "-").trim() + ".pdf";
  }

  static String wert(Document doc, String path) throws Exception {
    return XPathFactory.newInstance().newXPath().evaluate("string((" + path + ")[1])", doc).trim();
  }

  static boolean startsWith(byte[] b, String prefix) {
    byte[] p = prefix.getBytes(StandardCharsets.US_ASCII);
    if (b.length < p.length) return false;
    for (int i = 0; i < p.length; i++) if (b[i] != p[i]) return false;
    return true;
  }

  static void send(HttpExchange ex, int status, String type, String text) throws IOException {
    send(ex, status, type, text.getBytes(StandardCharsets.UTF_8));
  }

  static void send(HttpExchange ex, int status, String type, byte[] data) throws IOException {
    ex.getResponseHeaders().set("Content-Type", type);
    ex.sendResponseHeaders(status, data.length);
    try (var os = ex.getResponseBody()) {
      os.write(data);
    }
  }
}
