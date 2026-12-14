# Folge 31: n8n Agents - dein erster Agent

Ein KI-Agent ohne Workflow, mit Werkzeug und Gedächtnis

▶ Video: https://youtu.be/xlf761KfKpk

## Was du lernst

- Was Agents in n8n sind und wie sie sich vom AI Agent Node unterscheiden
- Einen Agent mit Modell und Anweisungen anlegen
- Eine Data Table als Werkzeug anhängen
- Den Agent im Test-Chat ausprobieren
- Den Agent veröffentlichen

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- n8n ab Version 2.46 (aufgenommen mit 2.48.7), Agents sind Preview
- Ein Zugang zu einem Modell, im Video OpenAI
- Eine Data Table „Bestellungen“ mit den Spalten kunde, email, sorte, status, bestellt_am (Text) und kilo (Zahl)

## Datenschutz

Mit OpenAI gehen deine Fragen und die Tabellenzeilen, die der Agent liest, an einen Anbieter in den USA. Stehen Kundendaten darin, brauchst du dafür eine Grundlage, mehr dazu in Folge 12. Als Modell lässt sich im Agent auch Mistral aus der EU wählen. Keine Rechtsberatung.

## Dateien

- [`e-rechnung-schreiben.json`](e-rechnung-schreiben.json) – Workflow „E-Rechnung schreiben“

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Quellen und weiterführende Seiten

- [n8n Community: Introducing n8n Agents](https://community.n8n.io/t/introducing-n8n-agents-a-new-way-to-build-agents-you-set-up-once-and-use-anywhere/306323)
- [n8n Changelog](https://docs.n8n.io/changelog)
