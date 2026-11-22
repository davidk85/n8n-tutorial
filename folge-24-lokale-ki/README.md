# Folge 24: Lokale KI oder Cloud? Der Vergleich

MacBook gegen RTX 5080, Kosten, Datenschutz und ein E-Mail-Filter mit Ollama

▶ Video: folgt

> Wichtig: Das ist keine Rechtsberatung. Das Video gibt den Wissensstand von November 2026 wieder, Gesetze und ihre Auslegung ändern sich. Für deinen konkreten Fall frag deine Datenschutzbeauftragte oder einen Anwalt.

## Was du lernst

- Wie Modellgröße und Quantisierung den Speicherbedarf bestimmen
- Den Unterschied zwischen VRAM und Unified Memory
- Warum die Speicherbandbreite die Tokens pro Sekunde bestimmt
- Was die Kontextlänge mit dem Speicher macht
- Kosten, Qualität und Datenschutz von lokaler KI und Cloud im Vergleich
- Einen E-Mail-Filter in n8n mit einem lokalen Modell bauen

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- Ollama auf deinem Rechner (https://ollama.com/download) mit dem Modell ministral-3:3b: `ollama pull ministral-3:3b`, Einrichtung in Folge 12
- Mailpit aus der docker-compose.yml im Wurzelordner (Postfach unter http://localhost:8025, n8n erreicht es unter http://mailpit:8025)
- Ein Ollama-Zugang in n8n mit der Base URL http://host.docker.internal:11434

## Datenschutz

Mails enthalten fast immer personenbezogene Daten: Namen, Adressen, oft mehr. In dieser Folge sortiert ein lokales Modell über Ollama die Mails, sie verlassen deinen Rechner also nicht. Die DSGVO gilt trotzdem, denn auch lokal verarbeitest du personenbezogene Daten. Nimmst du stattdessen einen Cloud-Anbieter außerhalb der EU, lies vorher [Folge 12](../folge-12-dsgvo/). Keine Rechtsberatung.

## Dateien

- [`e-mail-filter.json`](e-mail-filter.json) – Workflow „E-Mail-Filter“
- [`beispiel-mails.sh`](beispiel-mails.sh) – Legt acht erfundene Beispiel-Mails in Mailpit ab (`bash beispiel-mails.sh`)
- [`tokens-pro-sekunde.sh`](tokens-pro-sekunde.sh) – Misst, wie viele Tokens pro Sekunde ein Ollama-Modell schreibt (`bash tokens-pro-sekunde.sh ministral-3:8b`)

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Tempo eines Modells messen**

```
bash tokens-pro-sekunde.sh ministral-3:8b
```

**Befehl aus dem Video**

```
OLLAMA_HOST=192.168.178.148:11434 bash tokens-pro-sekunde.sh ministral-3:8b
```

**Tempo eines Modells auf einem anderen Rechner im Netz messen**

```
OLLAMA_HOST=192.168.1.20:11434 bash tokens-pro-sekunde.sh ministral-3:8b
```

**Beispiel-Mails in Mailpit ablegen**

```
bash beispiel-mails.sh
```

**URL im HTTP Request (Mails aus Mailpit holen)**

```
http://mailpit:8025/api/v1/messages
```

**Text to Classify im Text Classifier (Expression)**

```
Betreff: {{ $json.Subject }} Text: {{ $json.Snippet }}
```

**JSON im HTTP Request „Tag Kundenanfrage“ (Expression)**

```
{"IDs": ["{{ $json.ID }}"], "Tags": ["Kundenanfrage"]}
```

## Quellen und weiterführende Seiten

- [Apple: M5 mit 153 GB/s Speicherbandbreite](https://www.apple.com/newsroom/2025/10/apple-unleashes-m5-the-next-big-leap-in-ai-performance-for-apple-silicon/)
- [Apple: Technische Daten MacBook Pro](https://www.apple.com/de/macbook-pro/specs/)
- [NVIDIA: GeForce-Grafikkarten im Vergleich (RTX 5080, 960 GB/s)](https://www.nvidia.com/en-us/geforce/graphics-cards/compare/)
- [PCGH: Preise der RTX 5080 (November 2026)](https://www.pcgameshardware.de/Geforce-RTX-5080-Grafikkarte-281030/News/Preise-steigen-guenstige-Modelle-knapp-Preisvergleich-1558584/)
- [llama.cpp: Quantisierung und Bits pro Gewicht](https://github.com/ggml-org/llama.cpp/blob/master/tools/quantize/README.md)
- [Databricks: Warum die Generierung an der Speicherbandbreite hängt](https://www.databricks.com/blog/llm-inference-performance-engineering-best-practices)
- [Ollama-Doku: Kontextlänge](https://docs.ollama.com/context-length)
- [Ollama-FAQ: lokale Verarbeitung](https://docs.ollama.com/faq)
- [OpenAI: API-Preise](https://developers.openai.com/api/docs/pricing)
- [Anthropic: Claude-API-Preise](https://platform.claude.com/docs/en/about-claude/pricing)
- [Google: Gemini-API-Preise](https://aistudio.google.com/docs/pricing)
- [Mistral: Preise](https://mistral.ai/pricing)
- [Claude Team: Preise](https://claude.com/pricing)
- [ChatGPT Business: Abrechnung und Plätze](https://help.openai.com/en/articles/8792536-managing-billing-and-seats-in-chatgpt-business)
- [Google Workspace: Preise](https://workspace.google.com/intl/de/pricing.html)
- [OpenAI: Umgang mit API-Daten](https://developers.openai.com/api/docs/guides/your-data)
- [Anthropic: Training mit Daten aus kommerziellen Produkten](https://privacy.claude.com/en/articles/7996868-is-my-data-used-for-model-training)
- [LMArena: Text-Leaderboard](https://arena.ai/leaderboard/text)
- [BDEW-Strompreisanalyse](https://www.bdew.de/service/daten-und-grafiken/bdew-strompreisanalyse/)
- [DSGVO, Verordnung (EU) 2016/679 (EUR-Lex)](https://eur-lex.europa.eu/eli/reg/2016/679/oj?locale=de)
- [Ollama herunterladen](https://ollama.com/download)
