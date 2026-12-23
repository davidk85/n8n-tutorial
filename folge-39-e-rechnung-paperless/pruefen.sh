#!/usr/bin/env bash
# Vergleicht das Original-XML der XRechnung mit dem XML, das im abgelegten PDF in Paperless steckt.
# Holt das PDF aus dem Container „paperless“ und das XML daraus mit dem E-Rechnung-Umwandler. Aufruf: bash pruefen.sh
set -euo pipefail
cd "$(dirname "$0")"
UMWANDLER="${UMWANDLER:-http://localhost:8091}"
CONTAINER="${CONTAINER:-$(docker ps --format '{{.Names}}' | grep -E '^(yt-)?paperless$' | head -1)}"
hash() { if command -v sha256sum >/dev/null; then sha256sum; else shasum -a 256; fi | cut -c1-32; }

# Neuestes abgelegtes Original, dessen eingebettetes XML die Rechnungsnummer enthält.
tmp="$(mktemp -d)"; trap 'rm -r "$tmp"' EXIT
for pdf in $(docker exec "$CONTAINER" sh -c 'ls -t /usr/src/paperless/media/documents/originals/*.pdf | tr " " "?"'); do
  docker exec "$CONTAINER" sh -c "cat $pdf" > "$tmp/ablage.pdf"
  curl -sf --data-binary @"$tmp/ablage.pdf" "$UMWANDLER/xml" > "$tmp/ablage.xml" || continue
  grep -q "RE-2026-1243" "$tmp/ablage.xml" || continue
  echo "Original:  $(hash < rechnung-gruenkaffee.xml)"
  echo "Paperless: $(hash < "$tmp/ablage.xml")"
  cmp -s rechnung-gruenkaffee.xml "$tmp/ablage.xml" && echo "Das XML ist unverändert." || { echo "Das XML ist NICHT gleich."; exit 1; }
  exit 0
done
echo "Rechnung RE-2026-1243 liegt nicht in Paperless."; exit 1
