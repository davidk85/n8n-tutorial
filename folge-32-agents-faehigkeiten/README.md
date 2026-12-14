# Folge 32: n8n Agents mit Workflows und Skills

Der Agent schickt Mails, mit deiner Freigabe, und arbeitet nach Zeitplan

▶ Video: https://youtu.be/pPgwHUglFqo

## Was du lernst

- Einen Workflow als Fähigkeit an einen Agent hängen
- Vor dem Versand eine Freigabe verlangen
- Mit einem Skill festlegen, wie der Agent schreibt
- Den Agent nach Zeitplan arbeiten lassen
- Wann ein Workflow und wann ein Agent passt

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- Der Kaffee-Assistent aus Folge 31 (Agent mit der Data Table „Bestellungen“ als Werkzeug)
- Ein SMTP-Zugang: zum Testen Mailpit (Host mailpit, Port 1025, SSL aus, Postfach unter http://localhost:8025)
- Den Workflow kundenmail-schicken.json importieren und veröffentlichen, sonst kann der veröffentlichte Agent ihn nicht starten

## Datenschutz

Mit OpenAI gehen deine Fragen, die gelesenen Bestellungen und die Mailtexte an einen Anbieter in den USA. Als Modell lässt sich im Agent auch Mistral aus der EU wählen. Die Mails gehen in diesem Video nur an das Test-Postfach Mailpit. Keine Rechtsberatung.

## Dateien

- [`kundenmail-schicken.json`](kundenmail-schicken.json) – Workflow „Kundenmail schicken“
- [`kundenmail-schicken.json`](kundenmail-schicken.json) – Workflow „Kundenmail schicken“, den der Agent startet (in n8n importieren, SMTP-Zugang wählen, veröffentlichen)

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Eingaben im Trigger „When Executed by Another Workflow“**

```
email, betreff, text
```

## Quellen und weiterführende Seiten

- [n8n Community: Introducing n8n Agents](https://community.n8n.io/t/introducing-n8n-agents-a-new-way-to-build-agents-you-set-up-once-and-use-anywhere/306323)
- [n8n Changelog](https://docs.n8n.io/changelog)
