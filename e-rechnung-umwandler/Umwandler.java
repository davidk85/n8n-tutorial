// Kleiner HTTP-Dienst um Mustang (Apache 2.0, mustangproject.org) für die E-Rechnung-Folgen (n8n 29).
// POST /ubl mit einer E-Rechnung im Body: ZUGFeRD/Factur-X-PDF, XRechnung in CII oder XRechnung in UBL.
// Antwort ist immer die Rechnung als UBL-XML, so liest n8n alle Formate mit denselben Feldern.
// PDF: eingebettetes XML herauslösen. CII: mit Mustang nach UBL umwandeln. UBL: unverändert zurück.
// Keine Speicherung: Die Dateien liegen nur während der Anfrage in einem temporären Ordner.
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import org.mustangproject.CII.CIIToUBL;
import org.mustangproject.ZUGFeRD.ZUGFeRDImporter;

public class Umwandler {
  static final String PROFILE = "urn:fdc:peppol.eu:2017:poacc:billing:01:1.0";
  static final String CUSTOMIZATION = "urn:cen.eu:en16931:2017#compliant#urn:xeinkauf.de:kosit:xrechnung_3.0";

  public static void main(String[] args) throws IOException {
    HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
    server.createContext("/ubl", Umwandler::handle);
    server.createContext("/", ex -> send(ex, 200, "text/plain", "E-Rechnung-Umwandler: POST /ubl mit PDF oder XML\n"));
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
