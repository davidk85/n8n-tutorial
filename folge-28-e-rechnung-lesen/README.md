# Folge 28: E-Rechnungen lesen mit n8n

Was 2027 kommt und wie du eine XRechnung lesbar machst

▶ Video: https://youtu.be/BXaNy3ByFHM

> Wichtig: Das ist keine Rechtsberatung. Das Video gibt den Wissensstand von November 2026 wieder, Gesetze und ihre Auslegung ändern sich. Für deinen konkreten Fall frag deine Datenschutzbeauftragte oder einen Anwalt.

## Was du lernst

- Was sich mit der E-Rechnungspflicht ändert
- Wie XRechnung und ZUGFeRD aufgebaut sind
- Eine XML-Datei per Formular annehmen
- Mit dem XML-Node aus XML lesbare Felder machen
- Die wichtigsten Angaben als Übersicht zeigen

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- Die Beispielrechnung rechnung-gruenkaffee.xml aus diesem Ordner

## Datenschutz

E-Rechnungen enthalten Firmendaten, bei Einzelunternehmen auch Namen, dazu Bankverbindungen und Beträge. Hier läuft alles auf deinem eigenen n8n, ohne KI und ohne Cloud-Dienst. Die XML-Datei selbst musst du aufbewahren, die Übersicht ersetzt sie nicht. Keine Rechts- oder Steuerberatung.

## Dateien

- [`e-rechnung-lesen.json`](e-rechnung-lesen.json) – Workflow „E-Rechnung lesen“
- [`rechnung-gruenkaffee.xml`](rechnung-gruenkaffee.xml) – Beispiel-XRechnung zum Hochladen (erfundene Firmen und Daten, mit dem KoSIT-Validator geprüft)

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Text im Form Ending (Expression)**

```
{{ $json.lieferant }}, Rechnung {{ $json.rechnungsnummer }} vom {{ $json.rechnungsdatum }}: {{ $json.betrag }} Euro, fällig am {{ $json.faellig_am }}
```

## Quellen und weiterführende Seiten

- [IHK Stuttgart: E-Rechnung, Ende der Übergangsfrist ab 800.000 Euro Umsatz](https://www.ihk.de/stuttgart/fuer-unternehmen/recht-und-steuern/steuerrecht/steuermeldungen/e-rechnung-5864496)
- [Bundestag: Mögliche Verschiebung der E-Rechnungspflicht](https://dip.bundestag.de/vorgang/m%C3%B6gliche-verschiebung-der-einf%C3%BChrung-der-verpflichtenden-e-rechnung-f%C3%BCr-unternehmen/337968)
- [Händlerbund: Kommt ein Aufschub bei der E-Rechnungspflicht?](https://ohn.haendlerbund.de/recht/politik-gesetze/aufschub-e-rechnungspflicht)
- [KoSIT: XRechnung-Testsuite (Beispielrechnungen)](https://github.com/itplr-kosit/xrechnung-testsuite)
