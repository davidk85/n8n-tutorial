# Folge 39: E-Rechnungen in Paperless ablegen

Vom Postfach ins Archiv, das Original-XML bleibt dabei

▶ Video: https://youtu.be/8ABr31NXzbI

> Wichtig: Das ist keine Rechtsberatung. Das Video gibt den Wissensstand von Dezember 2026 wieder, Gesetze und ihre Auslegung ändern sich. Für deinen konkreten Fall frag deine Datenschutzbeauftragte oder einen Anwalt.

## Was du lernst

- Was du bei einer E-Rechnung aufbewahren musst
- Aus einer XRechnung ein lesbares PDF mit Original-XML machen
- Dokumente mit HTTP Request in Paperless ablegen
- Fehler mit dem Fehlerausgang abfangen
- Prüfen, ob das XML unverändert ist

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- Für Paperless einmal einen geheimen Schlüssel festlegen: in der Datei `.env` neben der docker-compose.yml die Zeile `PAPERLESS_SECRET_KEY=` mit einer langen zufälligen Zeichenfolge dahinter
- Umwandler, Test-Postfach und Paperless aus der docker-compose.yml im Wurzelordner: `docker compose --profile e-rechnung --profile paperless up -d`. Hast du den Umwandler schon aus Folge 29, baue ihn einmal neu: `docker compose --profile e-rechnung build e-rechnung-umwandler`
- Ein Konto in Paperless (http://localhost:8010, beim ersten Start legst du es an) und dein API-Token: oben rechts auf deinen Namen, Mein Profil, API-Authentifizierungstoken
- Ein Zugang „Header Auth“ in n8n mit Name Authorization und Value Token, Leerzeichen, dein API-Token
- Ein IMAP-Zugang in n8n: zum Testen Host greenmail, Port 3143, SSL aus, Benutzer rechnungen@roesterei-morgenrot.example, Passwort test
- Ein SMTP-Zugang: zum Testen Mailpit (Host mailpit, Port 1025, SSL aus, Postfach unter http://localhost:8025)

## Datenschutz

Rechnungen enthalten Firmendaten, bei Einzelunternehmen auch Namen, dazu Bankverbindungen und Beträge. Hier läuft alles auf deinem eigenen Rechner: n8n, der Umwandler, das Test-Postfach und Paperless, ohne KI und ohne Cloud-Dienst. Der Umwandler speichert nichts. Schütze Paperless mit einem guten Passwort, stelle es nicht offen ins Internet und denk an Backups. Keine Rechts- oder Steuerberatung.

## Dateien

- [`e-rechnungen-in-paperless-ablegen.json`](e-rechnungen-in-paperless-ablegen.json) – Workflow „E-Rechnungen in Paperless ablegen“
- [`testmails.sh`](testmails.sh) – Schickt die drei Beispielrechnungen an das Test-Postfach (`bash testmails.sh`)
- [`pruefen.sh`](pruefen.sh) – Vergleicht die XML im abgelegten PDF mit dem Original (`bash pruefen.sh`)
- [`rechnung-gruenkaffee.xml`](rechnung-gruenkaffee.xml) – Beispiel-XRechnung (UBL), erfundene Firmen
- [`verpackung-nord-zugferd.pdf`](verpackung-nord-zugferd.pdf) – Beispiel-ZUGFeRD-Rechnung (PDF mit XML darin), erfundene Firmen
- [`rechnung-tassen.pdf`](rechnung-tassen.pdf) – Gewöhnliche PDF-Rechnung ohne E-Rechnung darin, erfundene Firmen

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Adresse des Umwandlers**

```
http://e-rechnung-umwandler:8080/ablage
```

**Adresse zum Hochladen in Paperless**

```
http://paperless:8000/api/documents/post_document/
```

**Zugang Header Auth, Name**

```
Authorization
```

**Zugang Header Auth, Value**

```
Token DEIN_API_TOKEN
```

**Betreff der Mail (Expression)**

```
Bitte prüfen: {{ $json.subject }}
```

**Text der Mail (Expression)**

```
Der Anhang der Mail von {{ $json.from }} ist keine E-Rechnung oder ließ sich nicht umwandeln.
```

**Testrechnungen an das Postfach schicken**

```
bash testmails.sh
```

**XML im abgelegten PDF mit dem Original vergleichen**

```
bash pruefen.sh
```

## Quellen und weiterführende Seiten

- [Bundesfinanzministerium: Fragen und Antworten zur E-Rechnung (Aufbewahrung: Frage 13)](https://www.bundesfinanzministerium.de/Content/DE/FAQ/e-rechnung.html)
- [§ 14b Umsatzsteuergesetz: Aufbewahrung von Rechnungen](https://www.gesetze-im-internet.de/ustg_1980/__14b.html)
- [Paperless-ngx: Dokumentation der API](https://docs.paperless-ngx.com/api/)
- [Mustang: Open-Source-Bibliothek für ZUGFeRD und XRechnung](https://www.mustangproject.org/)
