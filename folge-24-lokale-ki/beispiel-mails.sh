#!/usr/bin/env bash
# Legt acht erfundene Beispiel-Mails für die Kaffeerösterei Morgenrot in Mailpit ab
# (Mailpit-API, Postfach unter http://localhost:8025). Aufruf: bash beispiel-mails.sh
set -euo pipefail
MAILPIT="${MAILPIT:-http://localhost:8025}"

send() { # Name, Absender, Betreff, Text
  curl -sf -X POST "$MAILPIT/api/v1/send" -H 'content-type: application/json' -d "{
    \"From\": {\"Name\": \"$1\", \"Email\": \"$2\"},
    \"To\": [{\"Name\": \"Kaffeerösterei Morgenrot\", \"Email\": \"hallo@morgenrot.example\"}],
    \"Subject\": \"$3\",
    \"Text\": \"$4\"}" >/dev/null
  echo "Mail: $3"
}

send "Jonas Weber" "jonas.weber@example.com" "Espresso für unser Café" \
  "Hallo, für mein Café in Leipzig möchte ich ab Dezember jeden Monat zehn Kilo Espresso fest bestellen. Können Sie mir ein Angebot schicken? Viele Grüße, Jonas Weber"
send "Verpackung Schmidt GmbH" "buchhaltung@verpackung-schmidt.example" "Rechnung 2026-1184" \
  "Sehr geehrte Damen und Herren, anbei erhalten Sie die Rechnung 2026-1184 über 412,30 Euro für 2.000 Kaffeetüten mit Ventil. Zahlbar bis 20. November 2026. Mit freundlichen Grüßen, Ihre Buchhaltung"
send "Kundenservice" "sicherheit@konto-pruefung.example" "Ihr Konto wird heute gesperrt!" \
  "Wir haben ungewöhnliche Aktivitäten festgestellt. Bestätigen Sie innerhalb von 24 Stunden Ihre Zugangsdaten über den folgenden Link, sonst wird Ihr Konto dauerhaft gesperrt."
send "Lea Hoffmann" "lea@example.com" "Röstkurs am Samstag?" \
  "Hallo zusammen, gibt es den Röstkurs auch an einem Samstag? Ich würde gern mit meiner Schwester kommen. Danke und liebe Grüße, Lea"
send "Stadtwerke Musterstadt" "rechnung@stadtwerke.example" "Ihre Abschlagsrechnung November" \
  "Guten Tag, Ihre Abschlagsrechnung für Strom im November beträgt 286,00 Euro. Der Betrag wird am 15. November 2026 von Ihrem Konto abgebucht. Ihre Stadtwerke"
send "Luxus Deals" "angebote@super-deals.example" "Nur heute: 90 % Rabatt auf Luxusuhren" \
  "Sichern Sie sich jetzt Ihre Traumuhr zum Sonderpreis! Nur solange der Vorrat reicht. Klicken Sie hier und sparen Sie bis zu 90 Prozent."
send "Miriam Okafor" "miriam@example.org" "Geschenke für unser Team" \
  "Guten Tag, wir suchen 40 Geschenkpackungen Kaffee mit unserem Firmenlogo für die Weihnachtsfeier. Ist das bis Mitte Dezember möglich? Beste Grüße, Miriam Okafor"
send "Grüne Bohne Import" "invoice@gruene-bohne.example" "Rechnung RB-7781 Rohkaffee" \
  "Hallo Morgenrot-Team, für die Lieferung von 60 Kilo Rohkaffee aus Äthiopien berechnen wir 1.140,00 Euro, Rechnungsnummer RB-7781. Bitte überweisen Sie innerhalb von 14 Tagen."
