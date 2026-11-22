# Folge 26: n8n 3.0 vorab testen

Migration Report, automatische Reparatur und die Beta im Test

▶ Video: folgt

## Was du lernst

- Den Fahrplan und die wichtigsten Änderungen von n8n 3.0 kennen
- Mit dem Migration Report betroffene Workflows finden
- Alte Nodes automatisch ersetzen lassen
- Die Beta von n8n 3 parallel mit einer Kopie der Daten starten
- Den Test-Container wieder entfernen

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- n8n mit der docker-compose.yml aus dem Wurzelordner dieses Repos (Folge 0), die Befehle laufen im Ordner n8n-tutorial
- Der Name des Volumes (n8n-tutorial_n8n_data) hängt vom Ordnernamen ab, prüfen mit `docker volume ls`
- Ein Backup wie in Folge 23, bevor du irgendetwas an deiner echten Instanz änderst

## Zum Kopieren

**n8n kurz anhalten**

```bash
docker compose stop n8n
```

**Leeres Volume für die Beta**

```bash
docker volume create n8n-tutorial_n8n_data_v3
```

**Daten in das neue Volume kopieren**

```bash
docker run --rm -v n8n-tutorial_n8n_data:/von -v n8n-tutorial_n8n_data_v3:/nach alpine:3.20 cp -a /von/. /nach/
```

**n8n wieder starten**

```bash
docker compose start n8n
```

**Beta 3.1.0 auf Port 5679 starten**

```bash
docker run -d --name n8n-v3 -p 5679:5678 -e N8N_SECURE_COOKIE=false -v n8n-tutorial_n8n_data_v3:/home/node/.n8n docker.n8n.io/n8nio/n8n:3.1.0
```

**Beta-Container entfernen**

```bash
docker rm -f n8n-v3
```

**Kopiertes Volume löschen**

```bash
docker volume rm n8n-tutorial_n8n_data_v3
```

## Quellen und weiterführende Seiten

- [n8n-Blog: Introducing n8n v3 (Fahrplan)](https://blog.n8n.io/introducing-n8n-v3)
- [n8n-Doku: v3.0 breaking changes](https://docs.n8n.io/changelog/v30-breaking-changes)
- [n8n-Doku: v3.0 migration tool (Migration Report)](https://docs.n8n.io/changelog/v30-migration-tool)
