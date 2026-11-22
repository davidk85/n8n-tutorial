# Folge 30: E-Rechnung schreiben und prüfen

XRechnung aus einem Formular, geprüft mit dem offiziellen Validator

▶ Video: https://youtu.be/2N4knSRvJMs

> Wichtig: Das ist keine Rechtsberatung. Das Video gibt den Wissensstand von November 2026 wieder, Gesetze und ihre Auslegung ändern sich. Für deinen konkreten Fall frag deine Datenschutzbeauftragte oder einen Anwalt.

## Was du lernst

- Was eine gültige XRechnung braucht
- Eine XRechnung aus einer Vorlage füllen
- Die Rechnung mit dem KoSIT-Validator prüfen
- Bei Fehlern den Grund im Formular zeigen
- Die XRechnung als Datei per Mail verschicken

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- Der KoSIT-Validator aus der docker-compose.yml im Wurzelordner: `docker compose --profile e-rechnung up -d`
- Ein SMTP-Zugang: zum Testen Mailpit (Host mailpit, Port 1025, SSL aus, Postfach unter http://localhost:8025)
- In der Vorlage im Node „XRechnung“ deine eigenen Angaben eintragen: Firma, Anschrift, Umsatzsteuer-ID, Kontakt und Bankverbindung

## Datenschutz

Rechnungen enthalten Firmendaten, bei Einzelunternehmen auch Namen, dazu Bankverbindungen und Beträge. Hier läuft alles auf deinem eigenen Rechner: n8n und der Validator, ohne KI und ohne Cloud-Dienst. Der Validator prüft nur und speichert nichts. Die verschickten Rechnungen musst du selbst aufbewahren. Keine Rechts- oder Steuerberatung.

## Dateien

- [`e-rechnung-schreiben.json`](e-rechnung-schreiben.json) – Workflow „E-Rechnung schreiben“
- [`basis.json`](basis.json) – Formular, Rechnungsdaten und XRechnung-Vorlage, Ausgangspunkt dieser Folge (in n8n importieren)

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Body im HTTP Request (Expression)**

```
{{ $json.xml }}
```

**Text im Form Ending „Rechnung abgelehnt“ (Expression)**

```
{{ $json.data.match(/\[BR-[^\]]+\][^.]*/)[0] }}
```

**Feld xml in Edit Fields (Expression)**

```
{{ $('XRechnung').item.json.xml }}
```

**Empfänger in Send Email (Expression)**

```
{{ $('Rechnungsdaten').item.json.email }}
```

## Quellen und weiterführende Seiten

- [IHK Stuttgart: E-Rechnung, Ende der Übergangsfrist ab 800.000 Euro Umsatz](https://www.ihk.de/stuttgart/fuer-unternehmen/recht-und-steuern/steuerrecht/steuermeldungen/e-rechnung-5864496)
- [Händlerbund: Kommt ein Aufschub bei der E-Rechnungspflicht?](https://ohn.haendlerbund.de/recht/politik-gesetze/aufschub-e-rechnungspflicht)
- [KoSIT: Validator (Prüfwerkzeug, Open Source)](https://github.com/itplr-kosit/validator)
- [KoSIT: Prüfregeln für die XRechnung (Validator-Konfiguration)](https://github.com/itplr-kosit/validator-configuration-xrechnung)
