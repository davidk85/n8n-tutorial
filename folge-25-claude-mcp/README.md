# Folge 25: Claude baut deine n8n-Workflows

n8n per MCP mit Claude Code verbinden, Workflows bauen, testen und ändern lassen

▶ Video: folgt

> Wichtig: Das ist keine Rechtsberatung. Das Video gibt den Wissensstand von November 2026 wieder, Gesetze und ihre Auslegung ändern sich. Für deinen konkreten Fall frag deine Datenschutzbeauftragte oder einen Anwalt.

## Was du lernst

- Den MCP-Zugang in n8n einschalten
- Claude Code mit einem Token verbinden
- Claude einen Workflow bauen und veröffentlichen lassen
- Das Ergebnis testen und von Claude ändern lassen
- Zugriff und Datenschutz im Blick behalten

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- n8n ab Version 2.18 mit Docker (Folge 0), hier 2.45.5
- Claude Code (claude.com/claude-code) mit einem Konto bei Anthropic, zum Beispiel Claude Pro
- Bei personenbezogenen Daten in Workflows, Ausführungen oder Tabellen: vorher klären, ob sie an Anthropic in den USA gehen dürfen

## Datenschutz

Über MCP liest Claude, was es zum Bauen braucht: Workflows, Node-Einstellungen und auf Wunsch auch Ausführungen und Data Tables. Darin können personenbezogene Daten stehen, in dieser Folge Namen und Telefonnummern aus dem Formular. Alles, was Claude liest, geht an Anthropic in die USA. Gib Claude deshalb nur Zugriff auf Workflows ohne solche Daten oder kläre die Übermittlung vorher, siehe [Folge 12](../folge-12-dsgvo/). Keine Rechtsberatung.

## Dateien

- [`rueckrufwuensche.json`](rueckrufwuensche.json) – Workflow „Rückrufwünsche“

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Befehl aus dem Video**

```
read -s N8N_MCP_TOKEN
```

**Befehl aus dem Video**

```
claude mcp add --transport http n8n http://localhost:5678/mcp-server/http --header "Authorization: Bearer $N8N_MCP_TOKEN"
```

**Auftrag an Claude**

```
claude -p "Baue in n8n einen Workflow „Rückrufwünsche“: Ein Formular unter dem Pfad rueckruf fragt Name, Telefonnummer und Anliegen ab (Feldnamen name, telefon, anliegen) und speichert jede Anfrage in einer Data Table „Rückrufe“ mit genau diesen Spalten. Lege die Tabelle an, nutze keine Notizzettel und keine Gruppen und veröffentliche den Workflow. Antworte in zwei kurzen Sätzen." --allowedTools "mcp__n8n__*"
```

**Änderung an Claude**

```
claude -p "Füge dem Formular im Workflow „Rückrufwünsche“ ein Pflichtfeld E-Mail (Feldname email) hinzu, speichere es in der Tabelle „Rückrufe“ in einer neuen Spalte email und veröffentliche die Änderung. Antworte in einem Satz." --allowedTools "mcp__n8n__*"
```

## Quellen und weiterführende Seiten

- [n8n-Doku: Zugriff auf den MCP-Server von n8n](https://docs.n8n.io/advanced-ai/mcp/accessing-n8n-mcp-server/)
- [Claude Code: MCP-Server verbinden](https://docs.claude.com/en/docs/claude-code/mcp)
- [DSGVO, Verordnung (EU) 2016/679 (EUR-Lex)](https://eur-lex.europa.eu/eli/reg/2016/679/oj?locale=de)
