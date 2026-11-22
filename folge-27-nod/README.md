# Folge 27: Nod: der KI-Agent von n8n

Nod selbst hosten, Aufgaben planen und mit n8n verbinden

▶ Video: folgt

## Was du lernst

- Was Nod ist und wohin deine Daten gehen
- Nod als eigenen Server mit Docker installieren
- Anmelden und ein Modell verbinden
- Aufgaben stellen und nach Zeitplan laufen lassen
- Nod über MCP mit n8n verbinden
- Nod in n8n arbeiten lassen
- Mit einer Regel festlegen, wann Nod vorher fragt

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- Der Workflow aus [Folge 11](../folge-11-tagesbericht/) – diese Folge baut darauf auf
- Docker Desktop (Mac, Windows) oder Docker Engine 25 mit Compose v2, dazu Git und OpenSSL
- Ein Zugang zu einem KI-Modell: ChatGPT Plus oder Pro, ein API-Schlüssel (z. B. OpenAI, Anthropic, Mistral) oder ein eigenes Modell
- n8n mit der docker-compose.yml aus dem Wurzelordner dieses Repos (Folge 0), MCP wie in Folge 25

## Datenschutz

Nod schickt deine Nachrichten, die Webseiten, die er liest, und Daten aus verbundenen Apps an das gewählte KI-Modell, bei OpenAI, Anthropic oder Google meist in die USA. Über MCP gehören dazu auch Workflows und Data Tables aus deinem n8n. Mistral sitzt in der EU, ein eigenes Modell (z. B. über Ollama) behält alles bei dir. Gmail, Outlook und andere Apps verbindet Nod über den Dienst Composio. Beim eigenen Server sind Nutzungsstatistiken ab Werk aus (NOD_ANALYTICS_ENABLED=false). Mit echten personenbezogenen Daten vorher klären, ob du sie dorthin schicken darfst, siehe Folge 12.

## Zum Kopieren

**Nod herunterladen**

```bash
git clone https://github.com/n8n-io/nod.git
```

**Befehl aus dem Video**

```bash
cd nod/deployment/self-host
```

**Konfiguration mit Token und Schlüsseln anlegen**

```
sh setup.sh
```

**Nod bauen und starten**

```bash
docker compose up -d --build --wait
```

**Token anzeigen (im Ordner nod/deployment/self-host)**

```
grep NOD_AUTH_TOKEN .env
```

## Quellen und weiterführende Seiten

- [Nod auf GitHub (n8n Labs)](https://github.com/n8n-io/nod)
- [Nod-Doku: Host your own server](https://nod.n8n.io/docs/deploy/self-host/)
- [n8n-Doku: Zugriff auf den MCP-Server von n8n](https://docs.n8n.io/advanced-ai/mcp/accessing-n8n-mcp-server/)
