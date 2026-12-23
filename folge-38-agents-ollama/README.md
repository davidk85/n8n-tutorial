# Folge 38: n8n Agents lokal mit Ollama

Ein KI-Agent, der auf deinem eigenen Rechner denkt

▶ Video: https://youtu.be/_R46XfGarrM

> Wichtig: Das ist keine Rechtsberatung. Das Video gibt den Wissensstand von Dezember 2026 wieder, Gesetze und ihre Auslegung ändern sich. Für deinen konkreten Fall frag deine Datenschutzbeauftragte oder einen Anwalt.

## Was du lernst

- Ollama als Modell in einem n8n Agent einrichten
- Warum in Docker nicht localhost als Adresse steht
- Eine Data Table als Werkzeug anhängen
- Warum der Agent mit veralteten Daten antworten kann und was hilft
- Welche lokalen Modelle mit Werkzeugen klarkommen

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- n8n ab Version 3.7 (aufgenommen mit 3.7.4), Agents sind Preview. Die docker-compose.yml dieses Repos startet eine ältere Version, das Update zeigt [Folge 34](../folge-34-3-update/): dort statt 3.4.1 die Version 3.7.4 eintragen und vorher sichern
- Ollama mit einem Modell, das Werkzeuge kann, im Video qwen3-vl:8b-instruct (gut 6 GB Download, geladen gut 10 GB Speicher)
- Eine Data Table „Bestellungen“ mit den Spalten kunde, email, sorte, status, bestellt_am (Text) und kilo (Zahl), Beispieldaten in bestellungen.csv (beim Anlegen „Import CSV“ wählen und bestellt_am von Datetime auf String stellen)
- n8n in Docker unter Linux: host.docker.internal braucht im Compose den Eintrag extra_hosts: host.docker.internal:host-gateway

## Datenschutz

Das Modell läuft über Ollama auf dem eigenen Rechner, Fragen und Tabellenzeilen gehen an keinen KI-Anbieter. Die DSGVO gilt trotzdem, sobald personenbezogene Daten dabei sind, mehr in [Folge 12](../folge-12-dsgvo/). Keine Rechtsberatung.

## Dateien

- [`bestellungen.csv`](bestellungen.csv) – Erfundene Bestellungen für die Data Table „Bestellungen“

## Zum Kopieren

**Modell laden**

```bash
ollama pull qwen3-vl:8b-instruct
```

**Befehl aus dem Video**

```bash
ollama ps
```

**Base URL, wenn n8n in Docker läuft**

```
http://host.docker.internal:11434
```

**Anweisungen des Agents**

```
Du bist der Kaffee-Assistent der Kaffeerösterei Morgenrot. Beantworte Fragen zu Bestellungen. Schlage dafür immer in der Tabelle Bestellungen nach und erfinde nichts. Antworte kurz und auf Deutsch.
```

## Quellen und weiterführende Seiten

- [n8n Release Notes 3.7.0 (Ollama in Agents)](https://github.com/n8n-io/n8n/releases/tag/n8n%403.7.0)
- [n8n: Ollama in Agents, technische Beschreibung](https://github.com/n8n-io/n8n/blob/master/packages/%40n8n/agents/docs/ollama.md)
- [Ollama: Modell qwen3-vl](https://ollama.com/library/qwen3-vl)
