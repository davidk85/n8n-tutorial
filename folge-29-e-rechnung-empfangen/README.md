# Folge 29: E-Rechnungen automatisch empfangen

Vom Postfach ins Eingangsbuch, mit XRechnung und ZUGFeRD

▶ Video: https://youtu.be/jt-5-p_uAI8

> Wichtig: Das ist keine Rechtsberatung. Das Video gibt den Wissensstand von November 2026 wieder, Gesetze und ihre Auslegung ändern sich. Für deinen konkreten Fall frag deine Datenschutzbeauftragte oder einen Anwalt.

## Was du lernst

- Wie E-Rechnungen ankommen
- Neue Mails mit dem Email Trigger (IMAP) abholen
- ZUGFeRD und XRechnung in dasselbe Format bringen
- Die Summe einer Rechnung mit If prüfen
- Ein Eingangsbuch als Data Table führen

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- Der E-Rechnung-Umwandler und das Test-Postfach aus der docker-compose.yml im Wurzelordner: `docker compose --profile e-rechnung up -d`
- Ein IMAP-Zugang in n8n: zum Testen Host greenmail, Port 3143, SSL aus, Benutzer rechnungen@roesterei-morgenrot.example, Passwort test
- Ein SMTP-Zugang: zum Testen Mailpit (Host mailpit, Port 1025, SSL aus, Postfach unter http://localhost:8025)
- Eine Data Table „Eingangsbuch“ mit den Spalten rechnungsnummer, rechnungsdatum, faellig_am, lieferant (Text) und betrag, netto, steuer (Zahl)

## Datenschutz

Rechnungen enthalten Firmendaten, bei Einzelunternehmen auch Namen, dazu Bankverbindungen und Beträge. Hier läuft alles auf deinem eigenen Rechner: n8n, der Umwandler und das Test-Postfach, ohne KI und ohne Cloud-Dienst. Der Umwandler speichert nichts. Die Mail mit der Original-Rechnung bleibt im Postfach, das Eingangsbuch ersetzt sie nicht. Keine Rechts- oder Steuerberatung.

## Dateien

- [`e-rechnungen-empfangen.json`](e-rechnungen-empfangen.json) – Workflow „E-Rechnungen empfangen“
- [`basis-folge-28.json`](basis-folge-28.json) – XML-Node und Edit Fields aus Folge 28, Ausgangspunkt dieser Folge (in n8n importieren)
- [`testrechnungen.sh`](testrechnungen.sh) – Schickt die drei Beispielrechnungen an das Test-Postfach (`bash testrechnungen.sh`)
- [`rechnung-gruenkaffee.xml`](rechnung-gruenkaffee.xml) – Beispiel-XRechnung (UBL), erfundene Firmen
- [`verpackung-nord-zugferd.pdf`](verpackung-nord-zugferd.pdf) – Beispiel-ZUGFeRD-Rechnung (PDF mit XML darin), erfundene Firmen
- [`verpackung-nord-cii.xml`](verpackung-nord-cii.xml) – Das XML, das in der ZUGFeRD-Rechnung steckt (Schreibweise CII)
- [`milchhof-elbtal-fehlerhaft.xml`](milchhof-elbtal-fehlerhaft.xml) – Absichtlich fehlerhafte XRechnung, die Summe stimmt nicht

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Testrechnungen an das Postfach schicken**

```
bash testrechnungen.sh
```

**Feld netto in Edit Fields (Expression)**

```
{{ $json['cac:LegalMonetaryTotal']['cbc:TaxExclusiveAmount'] }}
```

**Feld steuer in Edit Fields (Expression)**

```
{{ $json['cac:TaxTotal']['cbc:TaxAmount'] }}
```

**Links im If (Expression)**

```
{{ ($json.netto + $json.steuer).toFixed(2) }}
```

**Rechts im If (Expression)**

```
{{ $json.betrag.toFixed(2) }}
```

**Text der Mail „Bitte prüfen“ (Expression)**

```
Bei der Rechnung von {{ $json.lieferant }} passt die Summe nicht: {{ $json.netto }} + {{ $json.steuer }} ist nicht {{ $json.betrag }}.
```

## Quellen und weiterführende Seiten

- [IHK Stuttgart: E-Rechnung, Ende der Übergangsfrist ab 800.000 Euro Umsatz](https://www.ihk.de/stuttgart/fuer-unternehmen/recht-und-steuern/steuerrecht/steuermeldungen/e-rechnung-5864496)
- [Händlerbund: Kommt ein Aufschub bei der E-Rechnungspflicht?](https://ohn.haendlerbund.de/recht/politik-gesetze/aufschub-e-rechnungspflicht)
- [Mustang: Open-Source-Bibliothek für ZUGFeRD und XRechnung](https://www.mustangproject.org/)
- [KoSIT: XRechnung-Testsuite (Vorlage der Beispielrechnungen)](https://github.com/itplr-kosit/xrechnung-testsuite)
