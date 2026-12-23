# Folge 37: Belege per Foto auslesen mit Qwen 4

Bild hochladen, Qwen 4 liest es lokal, n8n trägt es in die Tabelle ein

▶ Video: https://youtu.be/oW2EUu0UJp4

> Wichtig: Das ist keine Rechtsberatung. Das Video gibt den Wissensstand von Dezember 2026 wieder, Gesetze und ihre Auslegung ändern sich. Für deinen konkreten Fall frag deine Datenschutzbeauftragte oder einen Anwalt.

## Was du lernst

- Ollama auf einem anderen Rechner in n8n anbinden
- Bilder mit dem AI Agent an ein lokales Modell schicken
- Eine Data Table als Werkzeug für den Agenten nutzen
- Das Ergebnis im Formular anzeigen
- Belege per Foto auslesen, ohne Cloud

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- Ollama ab 0.40.21 mit Qwen 4 (`ollama pull qwen4:35b-a3b`, 36 GB) auf deinem Rechner oder einem PC im Netz, siehe Folge 36
- Eine Data Table „Belege“ mit den Spalten haendler, datum, kategorie (Text) sowie brutto und mwst (Zahl)
- Läuft Ollama auf einem anderen Rechner: Ollama dort im Netz erreichbar machen (OLLAMA_HOST=0.0.0.0), Docker unter macOS braucht die Freigabe „Lokales Netzwerk“

## Datenschutz

Belege enthalten Firmendaten, Beträge und oft Namen. Darum liest hier Qwen 4 über Ollama auf einem Rechner im eigenen Netz, kein Bild geht an einen Cloud-Anbieter. Die DSGVO gilt trotzdem, sobald personenbezogene Daten dabei sind, mehr in [Folge 12](../folge-12-dsgvo/). Für die Buchhaltung bewahrst du die Originalbelege weiter ordnungsgemäß auf, die Tabelle ersetzt sie nicht. Keine Rechts- oder Steuerberatung.

## Dateien

- [`belege-auslesen.json`](belege-auslesen.json) – Workflow „Belege auslesen“
- [`kassenbon.png`](kassenbon.png) – Erfundener Kassenbon zum Hochladen
- [`rechnung-foto.jpg`](rechnung-foto.jpg) – Erfundene Rechnung als schräges Handyfoto

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Prompt im AI Agent**

```
Lies den Beleg im Bild aus und speichere ihn mit dem Werkzeug. Antworte danach in einem Satz, was du gespeichert hast.
```

**System Message im AI Agent**

```
Du bist eine Buchhaltungshilfe. Datum im Format JJJJ-MM-TT. brutto ist der Gesamtbetrag in Euro, mwst der Steuerbetrag in Euro (nicht der Satz). kategorie ist eine von: Büro, Reise, Bewirtung, Wareneinkauf, Sonstiges.
```

**Base URL für Ollama auf einem anderen Rechner im Netz (Beispiel)**

```
http://192.168.178.148:11434
```

**Text im Form Ending (Expression)**

```
{{ $json.output }}
```

## Quellen und weiterführende Seiten

- [Hugging Face: Modellkarte Qwen/Qwen4-35B-A3B](https://huggingface.co/Qwen/Qwen4-35B-A3B)
- [Ollama: Modell qwen4](https://ollama.com/library/qwen4)
- [n8n-Doku: AI Agent](https://docs.n8n.io/integrations/builtin/cluster-nodes/root-nodes/n8n-nodes-langchain.agent/)
- [n8n-Doku: Ollama Chat Model](https://docs.n8n.io/integrations/builtin/cluster-nodes/sub-nodes/n8n-nodes-langchain.lmchatollama/)
- [n8n-Doku: Data tables](https://docs.n8n.io/data/data-tables/)
- [DSGVO, Verordnung (EU) 2016/679 (EUR-Lex)](https://eur-lex.europa.eu/eli/reg/2016/679/oj?locale=de)
