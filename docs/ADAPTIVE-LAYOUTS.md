# Adaptive Layouts und Lokalisierung · Arbeitspaket 3

Diese Regeln gelten für alle neuen und bestehenden WebView-Ansichten. [Design-Tokens](DESIGNSYSTEM.md) und [Komponenten](KOMPONENTEN.md) bilden die Grundlage. Gemeinsame Reflow-Regeln stehen in [adaptive.css](../app/src/main/assets/adaptive.css). [adaptive.js](../app/src/main/assets/adaptive.js) ergänzt native Auswahlfelder und hält die Einzüge für Kopfzeile und Navigation aktuell.

## Layoutregeln

| Bereich | Verbindliche Regel |
| --- | --- |
| Text und Buttons | Text darf umbrechen. Buttonbreiten ergeben sich aus Inhalt und verfügbarem Platz. Verwende Mindesthöhen, flexible Innenabstände und mindestens 48 × 48 CSS-Pixel für reguläre Touch-Ziele. |
| Aktionsgruppen | Hält eine Zeile die Inhalte nicht mehr, stehen Aktionen untereinander. Lange Begriffe dürfen am Wortende oder mit sprachabhängiger Silbentrennung umbrechen. Die Schriftgröße folgt der Gerätepräferenz. |
| Auswahlfelder | Der ausgewählte Wert ist vollständig in einem umbrechenden Textfeld sichtbar. Das echte HTML-Auswahlfeld bleibt mit seinem Label über die gesamte Fläche bedienbar. |
| Karten und Dialoge | Karten wachsen mit dem Inhalt. Dialoge bleiben in der nutzbaren Fläche und scrollen bei Bedarf vertikal. Lange Felder bestimmen keine Mindestbreite der Seite. |
| Navigation und Fokus | Auf schmalen Geräten mit großer Schrift stehen die vier Ziele als 2 × 2 Raster am unteren Rand. Fokus- und Scroll-Einzüge folgen der gemessenen Navigation. Richtungstasten folgen der Leserichtung. |
| Querformat | Kompaktes Querformat unter 600 dp behält die bildschirmfüllende Chanukkia. Ab 600 dp nutzbarer Konfigurationshöhe stehen Einrichtung, Lernen, Kalender und Wissen auch im Querformat zur Verfügung. Android verwendet seine physische Konfigurationsausrichtung, damit die Bildschirmtastatur die Ansicht nicht in den Leuchtermodus schaltet. |
| Native Ränder | Die Android-Hülle berücksichtigt Systemleisten, Aussparungen und Tastatur vor der WebView. Die Leuchterszene nutzt die verfügbare Fläche und behält die SVG-Proportionen. |

Die Vorder- und Hintergrundrollen der Oberfläche folgen den AA-Kontrastwerten. Für normalen Text sind das 4,5:1. Aussagekräftige Rahmen werden mit mindestens 3:1 gegen ihre Basisflächen geprüft. Auswahl, Fortschritt, Wiedergabe und Tastaturfokus haben zusätzliche Text-, Form- oder Symbolmerkmale. Die neun räumlich gebundenen Kerzenbereiche können auf schmalen Geräten unter 48 dp breit werden. Die geführte Primäraktion bietet im Hochformat ein vollwertiges großes Bedienelement für die gleichen Anzündschritte.

Die WebView übernimmt ihre native Textskalierung. Die App verwendet den Android-Skalierungswert für die Entscheidung zur Anordnung, während die WebView die Schrift zeichnet. Der Browser-Test setzt die Schriftbasis auf bis zu 200 Prozent und prüft das Layout unabhängig vom konkreten WebView-Hersteller.

[Android-Schriftvergrößerung](https://developer.android.com/about/versions/14/features#non-linear-font-scaling) · [Android-Systemränder](https://developer.android.com/develop/ui/views/layout/edge-to-edge) · [WCAG 2.2 Kontrast](https://www.w3.org/WAI/WCAG22/Understanding/contrast-minimum.html) · [WCAG 2.2 Reflow](https://www.w3.org/WAI/WCAG22/Understanding/reflow.html)

## Sprachen und RTL

Unterstützt werden Deutsch, Englisch, Hebräisch, Französisch, Spanisch, Ukrainisch und Niederländisch. Die App wählt beim ersten Start eine verfügbare Sprache aus der Liste des Geräts. Spätere Änderungen in den Einstellungen werden gespeichert. `localization.js` enthält die zusätzlichen UI-Übersetzungen und die zentrale Sprachwahl, die auch das Erscheinungsbild verwendet. Ergänze mit jeder sichtbaren Funktion auch Dialogtexte, Fehlermeldungen, zugängliche Namen und Tooltips.

Nur Hebräisch setzt die Oberfläche auf RTL. Abstände und Ausrichtung verwenden logische CSS-Kanten. Richtungsabhängige Pfeile folgen RTL. Chanukkia, Kerzenziffern in der räumlichen Ansicht und die Anzündreihenfolge behalten ihre physische Richtung. Datum, Uhrzeit und Zähler in gemischten Zeilen werden getrennt ausgerichtet. Hebräische Gebete bleiben als `lang="he"` und `dir="rtl"` markiert. Schriftfamilie, Zeilenhöhe und Originalzeichen einschließlich Niqqud bleiben erhalten.

Die bereits vorhandenen hebräischen Texte, Transliterationen, Übersetzungen und Audioaufnahmen bleiben im Originalbestand erhalten. Für Niederländisch sind Gebetsübersetzungen hinzugekommen. Französisch und Spanisch haben neue Lokalisierungen von HaNerot Halalu an der Stelle erhalten, an der bisher die englische Fassung angezeigt wurde.

## Abnahme

`python tests/adaptive.py` prüft sieben Sprachen, Smartphone- und Tabletbreiten, Hoch- und Querformat, Text- und Touch-Grenzen, lange niederländische und hebräische Pseudolokalisierung mit rund 40 Prozent Verlängerung und bis zu 200 Prozent Schrift. Die Testfälle überprüfen RTL-Tastaturfokus sowie die unveränderte Kerzenreihenfolge. `tests/appearance.py` prüft den Kontrast der Farbrollen. `tests/browser.py` und `tests/components.py` prüfen die bestehenden Funktionen.

Die Android-Prüfung mit `Device481Test -e mode adaptive` braucht einen dedizierten Emulator mit Systemschrift 200 Prozent und einer simulierten Kameraaussparung. Aktuelle Ergebnisse und gerätespezifische Grenzen stehen im [QA-Protokoll](QA.md). Die repräsentativen Bilder liegen lokal im ignorierten Ordner `qa-output/designsystem-ap3`. TalkBack-Ansagen, Aussprache, systemeigene Auswahllisten und Erkennbarkeit der Vokalzeichen auf verschiedenen Displays bleiben Gegenstand einer manuellen Abnahme.
