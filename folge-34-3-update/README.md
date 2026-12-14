# Folge 34: n8n 3 ist da

Sicher updaten von 2.x, mit Migration Report und Backup

▶ Video: https://youtu.be/bPgVHpHtHhc

## Was du lernst

- Was sich mit n8n 3 als stabiler Version ändert
- Mit dem Migration Report prüfen, ob deine Workflows bereit sind
- Das komplette Docker-Volume vor dem Update sichern
- n8n per .env auf Version 3 heben
- Nach dem Update Version, Workflows und Webhooks prüfen

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- n8n mit der docker-compose.yml aus dem Wurzelordner dieses Repos (Folge 0), die Befehle laufen im Ordner n8n-tutorial
- Zuerst die letzte 2er-Version (2.49.9) wie in Folge 23, der Migration Report braucht mindestens 2.39
- Der Name des Volumes (n8n-tutorial_n8n_data) hängt vom Ordnernamen ab, prüfen mit `docker volume ls`

## Datenschutz

Ein Backup enthält alles: Workflows, Ausführungen mit Kundendaten und die Zugangsdaten samt Schlüssel. Bewahre es deshalb verschlüsselt auf, nicht unverschlüsselt in der Cloud, und lösche alte Backups nach einer festen Frist. Keine Rechtsberatung.

## Zum Kopieren

**n8n anhalten**

```bash
docker compose stop n8n
```

**Volume als Archiv sichern**

```bash
docker run --rm -v n8n-tutorial_n8n_data:/daten -v "$PWD":/backup alpine:3.20 tar czf /backup/n8n-volume.tar.gz -C /daten .
```

**Befehl aus dem Video**

```
ls -lh n8n-volume.tar.gz
```

**Backup wieder einspielen (n8n vorher mit docker compose stop n8n anhalten)**

```bash
docker run --rm -v n8n-tutorial_n8n_data:/daten -v "$PWD":/backup alpine:3.20 sh -c "cd /daten && tar xzf /backup/n8n-volume.tar.gz"
```

**Befehl aus dem Video**

```
cat .env
```

**Version 3.4.1 festlegen**

```
echo "N8N_VERSION=3.4.1" | tee .env
```

**Neue Version laden**

```bash
docker compose pull n8n
```

**n8n mit Version 3 starten**

```bash
docker compose up -d n8n
```

**Versionswechsel im Log**

```bash
docker compose logs n8n | grep "version change"
```

**Webhook aus Folge 1 aufrufen**

```bash
curl -s -X POST http://localhost:5678/webhook/begruessung -H "Content-Type: application/json" -d '{"name":"Anna"}'
```

## Quellen und weiterführende Seiten

- [n8n Release 3.4.1 auf GitHub (seit 1.12.2026 als stable markiert)](https://github.com/n8n-io/n8n/releases/tag/n8n%403.4.1)
- [n8n-Blog: Introducing n8n v3 (Fahrplan, Support für 2.x)](https://blog.n8n.io/introducing-n8n-v3)
- [n8n-Doku: v3.0 breaking changes](https://docs.n8n.io/changelog/v30-breaking-changes)
- [n8n-Doku: v3.0 migration tool (Migration Report)](https://docs.n8n.io/changelog/v30-migration-tool)
