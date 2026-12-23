# Folge 36: Qwen 4 lokal: Was du wirklich brauchst

Offenes KI-Modell auf 16 GB Grafikspeicher, ehrlich getestet

▶ Video: https://youtu.be/YflDVvET4YE

> Wichtig: Das ist keine Rechtsberatung. Das Video gibt den Wissensstand von Dezember 2026 wieder, Gesetze und ihre Auslegung ändern sich. Für deinen konkreten Fall frag deine Datenschutzbeauftragte oder einen Anwalt.

## Was du lernst

- Was Qwen 4 ist und wie Mixture of Experts funktioniert
- Wie viel Grafik- und Arbeitsspeicher Qwen 4 braucht
- Qwen 4 mit Ollama laden und das Tempo messen
- Open WebUI per Docker an Ollama anschließen
- Einen Kassenbon als Bild auslesen lassen

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- Ollama ab Version 0.40.21 (https://ollama.com/download), Qwen 4 mit `ollama pull qwen4:35b-a3b` (36 GB)
- Grafikspeicher und Arbeitsspeicher zusammen deutlich über 36 GB, im Video 16 GB Grafik und 64 GB Arbeitsspeicher
- Docker für Open WebUI (`docker compose -f open-webui.yml up -d`, danach http://localhost:3000)

## Datenschutz

Qwen 4 läuft hier über Ollama auf einem Rechner im eigenen Netz, Fragen und Fotos gehen an keinen Anbieter. Das Modell stammt vom Qwen-Team von Alibaba, die Gewichte laufen aber vollständig lokal. Die DSGVO gilt trotzdem, sobald du personenbezogene Daten verarbeitest, etwa Belege mit Namen: mehr in [Folge 12](../folge-12-dsgvo/). Open WebUI läuft in der Compose-Datei ohne Anmeldung und ist nur auf deinem Rechner erreichbar. Keine Rechtsberatung.

## Dateien

- [`open-webui.yml`](open-webui.yml) – Open WebUI für Ollama, mit Kontext 8192 und ohne eingebaute Werkzeuge (`docker compose -f open-webui.yml up -d`)
- [`tokens-pro-sekunde.sh`](tokens-pro-sekunde.sh) – Misst, wie viele Tokens pro Sekunde ein Ollama-Modell schreibt (`bash tokens-pro-sekunde.sh qwen4:35b-a3b`)
- [`kassenbon.png`](kassenbon.png) – Der erfundene Kassenbon aus dem Video zum Ausprobieren

## Zum Kopieren

**Ollama auf einem anderen Rechner im Netz ansprechen (Adresse anpassen)**

```
export OLLAMA_HOST=192.168.178.148:11434
```

**Ollama-Version prüfen (mindestens 0.40.21)**

```bash
ollama -v
```

**Qwen 4 herunterladen**

```bash
ollama pull qwen4:35b-a3b
```

**Geladene Modelle anzeigen**

```bash
ollama ps
```

**Tempo eines Modells messen**

```
bash tokens-pro-sekunde.sh qwen4:35b-a3b
```

**Open WebUI starten (Ollama auf einem anderen Rechner im Netz)**

```
OLLAMA_BASE_URL=http://192.168.178.148:11434 docker compose -f open-webui.yml up -d
```

**Die zwei wichtigen Einstellungen in der Compose-Datei**

```
grep -E 'num_ctx|builtin_tools' open-webui.yml
```

**Die Frage aus dem Video**

```
Schreib eine kurze, freundliche Mail an einen Kunden: Seine Bestellung verspätet sich um zwei Tage.
```

**Die Frage zum Kassenbon**

```
Lies diesen Kassenbon aus: Händler, Datum, Summe, MwSt-Betrag und alle Positionen.
```

**Nachfrage**

```
Rechne bitte nach: Ergeben die Positionen zusammen die Summe?
```

## Quellen und weiterführende Seiten

- [Hugging Face: Modellkarte Qwen/Qwen4-35B-A3B (Parameter, Experten, Lizenz)](https://huggingface.co/Qwen/Qwen4-35B-A3B)
- [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Ollama: Modell qwen4 und Dateigrößen](https://ollama.com/library/qwen4/tags)
- [Ollama 0.40.21 (Unterstützung für Qwen 4)](https://github.com/ollama/ollama/releases/tag/v0.40.21)
- [Unsloth: kleinere GGUF-Fassungen von Qwen 4](https://huggingface.co/unsloth/Qwen4-35B-A3B-GGUF)
- [Ollama-Doku: Kontextlänge](https://docs.ollama.com/context-length)
- [Open WebUI auf GitHub](https://github.com/open-webui/open-webui)
- [Open WebUI: Umgebungsvariablen](https://docs.openwebui.com/getting-started/env-configuration)
- [DSGVO, Verordnung (EU) 2016/679 (EUR-Lex)](https://eur-lex.europa.eu/eli/reg/2016/679/oj?locale=de)
