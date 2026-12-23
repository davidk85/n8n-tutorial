# n8n-Tutorials von ToolVibes

Begleitmaterial zu den n8n-Tutorials auf dem YouTube-Kanal **ToolVibes**: Workflows zum Importieren,
Beispieldateien und alle Befehle aus den Videos zum Kopieren. Jede Folge hat einen eigenen Ordner mit Anleitung.

## Folgen

| Folge | Thema | Level |
|---|---|---|
| 0 | [n8n mit Docker starten](folge-00-docker-start/) | Einsteiger |
| 1 | [Dein erster Webhook-Workflow](folge-01-webhook-basics/) | Einsteiger |
| 2 | [Dein erster KI-Agent in n8n](folge-02-ki-agent/) | Einsteiger |
| 3 | [Webhook absichern mit Header Auth](folge-03-webhook-absichern/) | Einsteiger |
| 4 | [Gib deinem KI-Agenten ein Gedächtnis](folge-04-ki-agent-gedaechtnis/) | Einsteiger |
| 5 | [RAG: KI-Agent mit eigenen Dokumenten](folge-05-rag-dokumente/) | Einsteiger |
| 6 | [Dokumente dauerhaft speichern mit Qdrant](folge-06-qdrant/) | Fortgeschritten |
| 7 | [Ein Chat für deinen KI-Agenten](folge-07-chat-trigger/) | Einsteiger |
| 8 | [Der Chatbot nimmt Kontaktanfragen auf](folge-08-kontaktanfragen/) | Einsteiger |
| 9 | [Verlässliche Antworten vom KI-Chatbot](folge-09-verlaessliche-antworten/) | Einsteiger |
| 10 | [Der KI-Chatbot auf deiner Webseite](folge-10-chat-webseite/) | Einsteiger |
| 11 | [Jeden Morgen ein Tagesbericht per Mail](folge-11-tagesbericht/) | Einsteiger |
| 12 | [KI-Workflows und die DSGVO](folge-12-dsgvo/) | Einsteiger |
| 13 | [IF und Switch: Anfragen verteilen](folge-13-if-switch/) | Einsteiger |
| 14 | [Texte mit KI sortieren](folge-14-texte-klassifizieren/) | Einsteiger |
| 15 | [Daten aus Text ziehen mit KI](folge-15-daten-extrahieren/) | Einsteiger |
| 16 | [Fehler abfangen in n8n](folge-16-fehler-abfangen/) | Einsteiger |
| 17 | [Schleifen in n8n verstehen](folge-17-schleifen/) | Einsteiger |
| 18 | [KI schreibt, Mensch gibt frei](folge-18-freigabe/) | Einsteiger |
| 19 | [Rechnungen automatisch auslesen](folge-19-rechnungen-auslesen/) | Einsteiger |
| 20 | [Dein eigenes Bestellformular](folge-20-bestellformular/) | Einsteiger |
| 21 | [KI-Newsletter aus RSS-Feeds](folge-21-ki-newsletter/) | Einsteiger |
| 22 | [Sub-Workflows als Bausteine](folge-22-sub-workflows/) | Einsteiger |
| 23 | [n8n in Docker sicher updaten](folge-23-update-backup/) | Einsteiger |
| 24 | [Lokale KI oder Cloud? Der Vergleich](folge-24-lokale-ki/) | Einsteiger |
| 25 | [Claude baut deine n8n-Workflows](folge-25-claude-mcp/) | Fortgeschritten |
| 26 | [n8n 3.0 vorab testen](folge-26-3-vorschau/) | Fortgeschritten |
| 27 | [Nod: der KI-Agent von n8n](folge-27-nod/) | Fortgeschritten |
| 28 | [E-Rechnungen lesen mit n8n](folge-28-e-rechnung-lesen/) | Einsteiger |
| 29 | [E-Rechnungen automatisch empfangen](folge-29-e-rechnung-empfangen/) | Fortgeschritten |
| 30 | [E-Rechnung schreiben und prüfen](folge-30-e-rechnung-schreiben/) | Fortgeschritten |
| 31 | [n8n Agents - dein erster Agent](folge-31-agents/) | Einsteiger |
| 32 | [n8n Agents mit Workflows und Skills](folge-32-agents-faehigkeiten/) | Fortgeschritten |
| 33 | [Dein n8n Agent als API](folge-33-agent-api/) | Fortgeschritten |
| 34 | [n8n 3 ist da](folge-34-3-update/) | Fortgeschritten |
| 35 | [Diese Nodes fallen in n8n 3 weg](folge-35-3-alte-nodes/) | Fortgeschritten |
| 36 | [Qwen 4 lokal: Was du wirklich brauchst](folge-36-qwen4-lokal/) | Einsteiger |
| 37 | [Belege per Foto auslesen mit Qwen 4](folge-37-qwen4-belege/) | Fortgeschritten |
| 38 | [n8n Agents lokal mit Ollama](folge-38-agents-ollama/) | Einsteiger |
| 39 | [E-Rechnungen in Paperless ablegen](folge-39-e-rechnung-paperless/) | Fortgeschritten |

## n8n starten

Du brauchst [Docker Desktop](https://www.docker.com/products/docker-desktop/). Dann im Ordner dieses Repos:

```bash
docker compose up -d
```

Danach http://localhost:5678 öffnen und beim ersten Start ein Konto anlegen. Die Folgen 0 bis 23 sind mit
n8n 2.44.7 aufgenommen, neuere mit n8n 2.49.9. Eine andere Version stellst du in `docker-compose.yml` ein,
wie ein Update sicher klappt, zeigt Folge 23.

Das startet n8n, Qdrant (Vektordatenbank ab Folge 6) und Mailpit (Test-Postfach ab Folge 11, http://localhost:8025). Nur n8n: `docker compose up -d n8n`.
Für die E-Rechnung-Folgen (ab 29) kommen der KoSIT-Validator, der E-Rechnung-Umwandler und ein Test-Postfach mit IMAP dazu: `docker compose --profile e-rechnung up -d`.
Ab Folge 39 gibt es Paperless-ngx als Dokumentenablage (http://localhost:8010): einmal `PAPERLESS_SECRET_KEY` mit einer langen zufälligen Zeichenfolge in die Datei `.env` schreiben, dann `docker compose --profile paperless up -d`.

Stoppen mit `docker compose down`. Deine Workflows und Dokumente bleiben in den Docker-Volumes erhalten.

## Hinweise

- Die Workflow-Dateien enthalten keine Zugangsdaten. Nach dem Import wählst du in den betroffenen Nodes deine eigenen aus.
- Tokens und Beispieldaten in den Videos sind nur Beispiele. Firmen wie die „Kaffeerösterei Morgenrot“ sind erfunden.
- Die Befehle nutzen `localhost:5678`. Läuft dein n8n woanders, setze deine eigene Adresse ein.
