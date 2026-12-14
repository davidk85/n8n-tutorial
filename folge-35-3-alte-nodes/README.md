# Folge 35: Diese Nodes fallen in n8n 3 weg

Function, Item Lists, Cron und Co. ersetzen, mit gleichem Ergebnis

▶ Video: https://youtu.be/HFHGpQfYeO4

## Was du lernst

- Welche Nodes in n8n 3 wegfallen und woran du sie erkennst
- Function und Function Item durch den Code-Node ersetzen
- Item Lists durch Remove Duplicates und Sort ersetzen
- Was der Migration Report selbst umbaut und wo er ablehnt
- Welcher Ersatz für die übrigen Nodes und die KI-Nodes gilt

## Voraussetzungen

- Ein laufendes n8n, zum Beispiel lokal mit Docker: [n8n starten](../README.md#n8n-starten)
- n8n 2.x (aufgenommen mit 2.49.9), alte Nodes laufen nur bis zur letzten 2er-Version
- Der Übungs-Workflow mit alten Nodes lässt sich in 2.49 nur importieren, wenn n8n mit `N8N_DEPRECATED_NODES_BLOCK=false` läuft

## Dateien

- [`tagesbericht-bestellungen.json`](tagesbericht-bestellungen.json) – Workflow „Tagesbericht Bestellungen“
- [`bestellungen-alt.json`](bestellungen-alt.json) – Übungs-Workflow „Tagesbericht Bestellungen“ mit Cron, Function, Function Item und Item Lists (nur n8n 2.x mit N8N_DEPRECATED_NODES_BLOCK=false)

## Workflow importieren

1. JSON-Datei öffnen und den gesamten Inhalt kopieren (auf GitHub: Button „Copy raw file“).
2. In n8n einen neuen, leeren Workflow öffnen und mit Strg+V (Mac: Cmd+V) einfügen.
3. Nodes mit Zugangsdaten öffnen und deine eigenen auswählen – die Dateien enthalten keine.
4. Speichern und oben rechts mit „Publish“ veröffentlichen, damit die Production-URLs funktionieren.

## Zum Kopieren

**Code-Node „Summe“ (Run Once for All Items)**

```
const items = $input.all();
let summe = 0;
for (const item of items) {
  summe += item.json.brutto;
}
return [{ json: { bestellungen: items.length, summe: Math.round(summe * 100) / 100 } }];

```

**Code-Node „Bestellungen“ (Run Once for All Items, Code unverändert)**

```
// Bestellungen von gestern (Beispieldaten)
return [
  { json: { nr: 1001, kunde: 'Anna', netto: 42 } },
  { json: { nr: 1002, kunde: 'Ben', netto: 120 } },
  { json: { nr: 1001, kunde: 'Anna', netto: 42 } },
  { json: { nr: 1003, kunde: 'Clara', netto: 75 } },
  { json: { nr: 1004, kunde: 'David', netto: 18 } }
];

```

**Code-Node „Brutto berechnen“ (Run Once for Each Item)**

```
const item = $json;
item.brutto = Math.round(item.netto * 119) / 100;
return item;

```

## Quellen und weiterführende Seiten

- [n8n-Doku: v3.0 breaking changes (Liste aller entfernten Nodes und ihr Ersatz)](https://docs.n8n.io/changelog/v30-breaking-changes)
- [n8n-Doku: v3.0 migration tool (Migration Report)](https://docs.n8n.io/changelog/v30-migration-tool)
- [n8n-Doku: Code node](https://docs.n8n.io/integrations/builtin/core-nodes/n8n-nodes-base.code/)
