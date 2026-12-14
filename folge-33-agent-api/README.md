# Folge 33: Dein n8n Agent als API

Shop, Skript oder Tool fragen den Agent, mit Token und Freigabe

▶ Video: https://youtu.be/ZXRXUOQAZ7Y

## Was du lernst

- Einem Agent den Kanal API geben
- Den Kanal mit einem Token schützen
- Den Agent per curl fragen und die Antwort lesen
- Eine Freigabe per API erteilen
- Anfragen unter Sessions nachsehen

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- n8n ab Version 2.49 (Agents sind Preview)
- Der Kaffee-Assistent aus Folge 32: Agent mit der Data Table „Bestellungen“ und dem Workflow „Kundenmail schicken“ mit Require approval
- Ein SMTP-Zugang: zum Testen Mailpit (Host mailpit, Port 1025, SSL aus, Postfach unter http://localhost:8025)
- curl und jq im Terminal

## Datenschutz

Mit OpenAI als Modell gehen die Fragen, die gelesenen Bestellungen und die Mailtexte an einen Anbieter in den USA. Als Modell lässt sich im Agent auch Mistral aus der EU wählen. Die Mails gehen in diesem Video nur an das Test-Postfach Mailpit. Keine Rechtsberatung.

## Dateien

- [`kundenmail-schicken.json`](kundenmail-schicken.json) – Workflow „Kundenmail schicken“
- [`kundenmail-schicken.json`](kundenmail-schicken.json) – Workflow „Kundenmail schicken“ aus Folge 32, den der Agent mit Freigabe startet (importieren, SMTP-Zugang wählen, veröffentlichen)

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Zufälligen Token erzeugen (im Terminal)**

```bash
openssl rand -hex 24
```

**Adresse des Agents (aus dem Dialog des Kanals API)**

```
export AGENT_URL=http://localhost:5678/agent-webhook/{agentId}/responses
```

**Anfrage ohne Token**

```bash
curl -s $AGENT_URL -H 'Content-Type: application/json' -d '{"input": "Welche Bestellungen sind offen?"}' | jq
```

**Anfrage mit Token (jq zeigt nur Gespräch und Text)**

```bash
curl -s $AGENT_URL -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' -d '{"input": "Welche Bestellungen sind offen?"}' | jq '{conversation, output: .output[0].content[0].text}'
```

**Token als Variable (deinen eigenen Token aus den Zugangsdaten, ohne „Bearer“)**

```
export TOKEN=dein-token
```

**Auftrag, der eine Freigabe braucht**

```bash
curl -s $AGENT_URL -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' -d '{"input": "Schreib Jonas Becker, dass seine Bestellung morgen verschickt wird."}' | tee antwort.json | jq '.output[1]'
```

**Freigabe erteilen (approved false lehnt ab)**

```bash
curl -s "$(jq -r '.output[1].url' antwort.json)" -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' -d '{"approved": true}' | jq -r '.output[0].content[0].text'
```

## Quellen und weiterführende Seiten

- [n8n Release 2.49.0 (API-Kanal für Agents)](https://github.com/n8n-io/n8n/releases/tag/n8n%402.49.0)
- [OpenAI: Responses API](https://platform.openai.com/docs/api-reference/responses)
