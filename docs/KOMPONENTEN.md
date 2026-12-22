# Komponenten und Layout · Arbeitspaket 2

## Komponenten

[Komponenten-Styles](../app/src/main/assets/components.css) verwenden die [Design-Tokens](DESIGNSYSTEM.md) für Farbe, Fläche, Form, Abstand, Typografie und Bewegung. [Komponenten-JavaScript](../app/src/main/assets/components.js) setzt gemeinsame Symbole, zugängliche Namen, Wiedergabeanzeigen und Kategorien. Bedienelemente verwenden native HTML-Semantik für Buttons, Eingaben, `details` und `dialog`. Die Tab-Leiste unterstützt Pfeiltasten, Pos1 und Ende sowie die Leserichtung der Oberfläche.

| Komponente | Sichtbare Fläche | Berührungsziel |
| --- | --- | --- |
| Primärer Textbutton | Kapsel ab 48 CSS-Pixeln | mindestens 48 × 48 |
| Sekundärer Textbutton | Kapsel ab 40 CSS-Pixeln | mindestens 48 × 48 |
| Symbolbutton, Play und Stop | Kreis mit 40 CSS-Pixeln, Symbol mit 20 CSS-Pixeln | 48 × 48 |
| Schalter | Spur binnen 52 × 32 CSS-Pixeln | 52 × 48 |
| Auswahlfeld und aufklappbare Zeile | mindestens 48 CSS-Pixel hoch | mindestens 48 CSS-Pixel hoch |
| Navigation | 32 CSS-Pixel hoher Auswahlindikator | mindestens 64 CSS-Pixel hoch |

Die Touch-Fläche gehört zum Element. Eine davon um 4 CSS-Pixel eingerückte Farbfläche zeichnet die sekundären Kapseln und Symbolkreise. Bei Tastaturfokus erscheint ein Ring. Gedrückt, ausgewählt und deaktiviert ändern Farbe, Kontur oder Deckkraft. Play und Stop verwenden denselben Button und dieselbe Fläche. Lange Texte brechen um, schmale Ansichten lassen Button-Gruppen in weitere Zeilen fließen.

## Symbolik und Aktionen

Die UI verwendet lokal eingebundene Symbole aus [Lucide 0.468.0](https://github.com/lucide-icons/lucide/tree/0.468.0), mit einem eigenen Chanukkia-Symbol im gleichen Raster. Symbolbuttons erhalten einen lokalisierten zugänglichen Namen und Tooltip. Der Play-Pfeil ist optisch leicht versetzt, Richtungspfeile berücksichtigen RTL. [Lizenzhinweise](../NOTICE.md)

Musik und Einstellungen teilen sich die kompakten Symbolbuttons in der Kopfzeile. Der Musikdialog hat eine Wiedergabesteuerung, eine Aufnahmeauswahl und einen Lautstärkeregler. Jede Brachot-Aufnahme und HaNerot Halalu haben im Ritual und im Lernen ihre Steuerung an der Überschrift. Die Anzeige folgt dem Medienelement auch bei Unterbrechung und natürlichem Ende. Beim Neustart sichert die bestehende Rückgängig-Funktion Kerzen- und Zeremonienstand des aktuellen Abends.

Der Kalender erstellt die Grußkarte weiterhin lokal als PNG. Neben der Vorschau stehen Speichern und, wo unterstützt, Teilen bereit. In der Android-WebView öffnet die Teilen-Aktion die Systemauswahl mit einer vorübergehend lesbaren Kopie des PNG. Der lokale WebView-Ursprung lädt die App-Ressourcen ohne Netzwerkzugriff. Die Android-Anbindung behandelt die Teilen-Aktion nur nach einer Berührung oder gleichwertigen Benutzeraktion auf der App-Seite.

Die Abstände 4, 8, 12, 16, 24 und 32 CSS-Pixel dienen eng zusammengehörigen Elementen, Nachbarn, Gruppen, Inhaltsrändern, Abschnitten und größeren Bereichen. Einstellungszeilen gliedern sich primär über Abstand. Karten und selten genutzte Inhalte behalten Überschriften, Auswahlindikatoren und aufklappbare Bereiche. Die Hauptaktionen bleiben mit Text beschriftet.

## Prüfung und Bildschirmaufnahmen

`python tests/components.py` misst Touch-Flächen und Symbolgrößen, prüft sichtbare Geometrie in Interaktionszuständen und überprüft Musik, Brachot, HaNerot Halalu, Neustart und Rückgängig, Navigation, Dialoge sowie sieben Sprachen bei 320, 393 und 560 CSS-Pixeln Breite.

Der Android-Instrumentierungslauf mit `-e mode components` prüft die Geometrie in der WebView, tatsächliche Audio-Wiedergabe und die Android-Teilen-Auswahl mit einer synthetisch erzeugten Grußkarte. Die Ergebnisse stehen im [QA-Protokoll](QA.md).

Die lokalen Vorher-Nachher-Aufnahmen unter `qa-output/designsystem-ap2` verwenden dieselbe synthetische Zeremonie und dieselbe Chrome-Ansichtsgröße. Sie zeigen Chanukkia, Brachot, HaNerot Halalu, Einstellungen und Musikdialog.


Für Platzmangel, große Schrift und Sprache gelten die [adaptiven Layoutregeln](ADAPTIVE-LAYOUTS.md).
