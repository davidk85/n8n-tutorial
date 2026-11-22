#!/usr/bin/env bash
# Schickt drei erfundene E-Rechnungen als Mail an das Test-Postfach rechnungen@roesterei-morgenrot.example
# (GreenMail aus der docker-compose.yml, SMTP auf localhost:3025). Aufruf: bash testrechnungen.sh
# Eine XRechnung (XML), eine ZUGFeRD-Rechnung (PDF mit XML darin) und eine fehlerhafte XRechnung (Summe stimmt nicht).
set -euo pipefail
cd "$(dirname "$0")"
SMTP="${SMTP:-smtp://localhost:3025}"
AN="rechnungen@roesterei-morgenrot.example"

schicke() { # Absender, Betreff, Datei, Typ
  curl -s --url "$SMTP" --mail-from "$1" --mail-rcpt "$AN" \
    -H "From: $1" -H "To: $AN" -H "Subject: $2" \
    -F "=Guten Tag, anbei unsere Rechnung. Viele Grüße;type=text/plain; charset=utf-8;encoder=quoted-printable" \
    -F "datei=@$3;type=$4;encoder=base64"
  echo "verschickt: $2 ($3)"
}

schicke buchhaltung@gruenkaffee.example "Rechnung RE-2026-1243" rechnung-gruenkaffee.xml application/xml
schicke rechnung@verpackung-nord.example "Ihre Rechnung VN-88412" verpackung-nord-zugferd.pdf application/pdf
schicke rechnung@milchhof-elbtal.example "Rechnung MH-2026-0611" milchhof-elbtal-fehlerhaft.xml application/xml
