#!/usr/bin/env bash
# Misst, wie schnell ein Ollama-Modell schreibt (Tokens pro Sekunde), mit Kontextlänge 8192.
# Aufruf:  bash tokens-pro-sekunde.sh ministral-3:8b
# Anderer Rechner im Netz:  OLLAMA_HOST=192.168.1.20:11434 bash tokens-pro-sekunde.sh ministral-3:8b
set -euo pipefail
MODEL="${1:-ministral-3:3b}"
HOST="${OLLAMA_HOST:-localhost:11434}"
case "$HOST" in http*) ;; *) HOST="http://$HOST" ;; esac
PROMPT="Erkläre in etwa 150 Wörtern, wie eine Kaffeerösterei ihre Bohnen röstet."
BODY="{\"model\": \"$MODEL\", \"prompt\": \"$PROMPT\", \"stream\": false, \"think\": false,
  \"options\": {\"num_ctx\": 8192, \"num_predict\": 300, \"temperature\": 0, \"seed\": 1}}"

# Einmal laden und aufwärmen, dann messen
curl -sf "$HOST/api/generate" -d "{\"model\": \"$MODEL\", \"prompt\": \"Hallo\", \"stream\": false, \"think\": false, \"options\": {\"num_ctx\": 8192, \"num_predict\": 5}}" >/dev/null
JSON=$(curl -sf "$HOST/api/generate" -d "$BODY")

num() { echo "$JSON" | grep -o "\"$1\":[0-9]*" | cut -d: -f2; }
awk -v m="$MODEL" -v h="$HOST" -v n="$(num eval_count)" -v d="$(num eval_duration)" \
    -v pn="$(num prompt_eval_count)" -v pd="$(num prompt_eval_duration)" 'BEGIN {
  printf "Modell:    %s\nRechner:   %s\n", m, h
  printf "Antwort:   %d Tokens in %.1f s\n", n, d / 1e9
  printf "Tempo:     %.1f Tokens pro Sekunde\n", n / (d / 1e9)
}'
