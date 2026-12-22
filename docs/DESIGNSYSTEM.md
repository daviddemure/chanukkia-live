# Designsystem 2.0 · Arbeitspaket 1

## Bestandsaufnahme

Die Oberfläche ist eine lokal ausgelieferte HTML-Anwendung in einer Android-WebView. Die Seite, ihre Styles, das JavaScript und die Medien kommen von derselben virtuellen HTTPS-Adresse. Java erlaubt nur explizit aufgeführte Dateien und sperrt Netz-, Dateisystem- und Content-Provider-Zugriffe. Der lokale Speicher enthält Einstellungen und Fortschritt. Die Activity verwaltet unter anderem Systemleisten, Rotation und Lebenszyklus.

Vor dem Umbau lagen mehrere einander überschreibende helle und dunkle Paletten, wiederholte Regeln für Bedienelemente und verschiedene Schriftgrößen für denselben Gebetsstil in `index.html`. Die Gebetsschriftgröße überschrieb auch die Unterschiede zwischen Übersetzung und Transliteration. Das native Theme und die WebView verwendeten eigene Startfarben. Die HTML-Auswahl bot System, Hell und Dunkel.

## Farbrollen und Oberflächen

[`design-tokens.css`](../app/src/main/assets/design-tokens.css) definiert die Rollen. [`ui.css`](../app/src/main/assets/ui.css) verwendet sie für die Oberfläche. Die Struktur folgt Material 3 Expressive mit klarer Oberflächenhierarchie, gefüllten Primäraktionen, tonalen Zuständen und großzügigen Zielflächen.

| Rolle | Verwendung | Hell | Dunkel | OLED |
| --- | --- | --- | --- | --- |
| `brand` | App-Titel | `#856126` | `#D6B477` | wie Dunkel |
| `brand-on-container` | Bracha-Überschriften | `#805C22` | `#D6B477` | wie Dunkel |
| `surface` | Seitenfläche | `#F1EFEA` | `#15171C` | `#000000` |
| `surface-container` | Karten und Navigation | `#E9E5DD` | `#202228` | `#111216` |
| `surface-container-high` | neutrale Schaltflächen und Auswahlgruppen | `#E1DCD3` | `#2B2D33` | `#1C1E23` |
| `surface-field` | Eingabefelder | `#FCFAF6` | `#24262C` | `#15171C` |
| `on-surface`, `on-surface-variant` | Haupttext und ergänzende Informationen | Anthrazit und Dunkelgrau | Warmweiß und Hellgrau | wie Dunkel |
| `outline`, `outline-variant` | Eingaberänder und dezente Trennung | neutrale Rahmen | neutrale Rahmen | wie Dunkel |
| `primary`, `on-primary` | Primäraktion und Beschriftung | Standard `#75541F` und `#FFFCF6` | Standard `#D6B477` und `#221805` | wie Dunkel |
| `primary-container`, `on-primary-container` | tonale Aktionen, Auswahl und Vorschau | Standard `#EDDDC3` und `#352609` | Standard `#44361E` und `#F5E2BD` | wie Dunkel |
| `focus-ring` | Tastaturfokus auf neutralen Flächen | Primärakzent | Primärakzent | Primärakzent |
| `tertiary`, `tertiary-container`, `on-tertiary-container` | Zeremonieabschnitt | gedecktes Grün | aufgehelltes Grün | wie Dunkel |

Die hellere Markenfarbe bleibt auf Warmweiß. Der dunklere Messington erreicht auf Gebetskarten rund 4,81:1. Längere Gebete nutzen `on-surface`. `scene-*` enthält die bisherigen hellen und dunklen Szenenfarben für Hintergrund, Rahmen und Markierung. SVG, Kerzenmaterialien, Flammen, Wachs, Licht, Schatten, Bühnengeometrie und Szenenanimation verwenden ihre bestehenden Regeln.

## Typografie, Form, Abstand und Bewegung

| Textrolle | Standardgröße | Gestaltung |
| --- | --- | --- |
| App-Titel | 24 | Gewicht 650, Zeilenhöhe 1,2 |
| Seitenüberschrift | 22 | Gewicht 650, Zeilenhöhe 1,3 |
| Abschnitt und Bracha | 18 | Gewicht 650, Zeilenhöhe 1,3 |
| Hebräisches Gebet | 26 | hebräische Android-Schriftfamilien, normales Schriftgewicht und Zeichenabstand, Zeilenhöhe 1,85, RTL |
| Transliteration | 18 | Zeilenhöhe 1,55 |
| Übersetzung | 16 | Zeilenhöhe 1,55 |
| Schaltflächenbeschriftung | 14 | Gewicht 600, kompakte Varianten mit 12 |
| Zusatzinformation | 12 oder 14 | abstufbarer Kontrast |
| Countdown und Zeit | 18 für den Countdown | tabellarische Ziffern auch in Kalender und Zeitfeldern, abhängig von der Schrift |

Die Größen sind als `rem` relativ zur Schriftbasis definiert. Bei 16 CSS-Pixeln Basis ergeben sich die Tabellenwerte. Der gespeicherte Gebetsschriftregler skaliert alle drei Gebetsrollen proportional zur Einstellung 18.

- `space-*` stellt 2, 4, 6, 8, 12, 16, 20, 24 und 32 CSS-Pixel für Abstände und Innenabstände bereit. `size-*` definiert unter anderem 48 für Berührungsziele, 24 und 20 für Symbole, 56 für kompakte Steuerleisten und 64 für Navigation. Responsive Layoutgrenzen und die Bühnengeometrie stehen bei ihren Komponenten.
- `shape-*` umfasst Radien von 8, 12, 16, 20 und 28 CSS-Pixeln, Kapseln und Kreise. Karten und Aktionen verwenden Form und Füllung zur Gewichtung.
- `motion-short` und `motion-medium` definieren 180 und 250 ms, `motion-easing` die Übergangskurve. Die Oberfläche respektiert reduzierte Bewegung. `state-*` legt 8 % für Hover, 12 % für gedrückt und 55 % Deckkraft für deaktivierte Aktionen fest. Auswahl ist zusätzlich an Form, Füllung oder einem Häkchen erkennbar. Tastaturfokus hat einen sichtbaren Ring.

## Akzentwahl und Android

`prefs.theme` speichert System, Hell, Dunkel oder OLED. `prefs.accent` speichert Standard, Android-Systemfarbe, eine der neun Vorgaben oder eine eigene Farbe. `prefs.accentColor` hält die letzte freie Farbe als sechsstelligen Hex-Wert. Bestehende Installationen erhalten beim Laden Standardwerte. Textsicherungen mit und ohne Akzentfelder lassen sich wiederherstellen. Der interaktive Vorschauknopf reagiert auf Betätigung und verwendet die aktiven Akzentrollen.

Ab Android 12 liefert die Activity die primären Tonwerte `system_accent1_*` über einen einseitigen Aufruf mit `evaluateJavascript`. Das Paket sendet den nativen Nachtmodus und die beiden Tonwertsätze beim Laden, bei Konfigurationswechsel und bei erneuter Fokussierung der Activity. Die WebView verwendet nur validierte Hex-Werte. Bei fehlender Palette gilt der Standard und die Auswahl bleibt für einen späteren Gerätewechsel erhalten. Der Browser ermittelt die Systemhelligkeit über seine Medienabfrage. Das native Fenster verwendet die statischen Markenfarben für Startfläche und Android-Theme.

Farbvorgaben und freie Farben ergeben vier Akzentrollen aus sRGB-Mischungen. Die WebView prüft die Primärfarbe gegen die neutralen Oberflächen und die Textfarben gegen ihre Akzentflächen. Sie verschiebt betroffene Tonwerte schrittweise zu helleren oder dunkleren Ankern, bis ein Kontrast von mindestens 4,5:1 erreicht ist. Android-Tonwerte durchlaufen dieselbe Kontrastprüfung. Oberflächen und Markenfarben bleiben bei einem Wechsel der Akzentquelle stabil.

[Android-Farben und Material You](https://developer.android.com/design/ui/mobile/guides/styles/color) · [Dunkles Design in der WebView](https://developer.android.com/develop/ui/views/layout/webapps/dark-theme)

## Verifikation

`python tests/appearance.py` prüft alle Akzentquellen in Hell, Dunkel, OLED und System mit heller und dunkler Vorgabe. Dazu kommen kontrastkritische freie Farben, gespeicherte Auswahl nach Neuladen, Backup und Wiederherstellung, sechs Sprachen, Szenenisolierung und der Android-Palettenwechsel mit und ohne verfügbare Tonwerte.

Der instrumentierte Modus `appearance` prüft die native Systemfarbe, OLED, einen individuellen Akzent und die Persistenz in der echten Android-WebView. Die allgemeine Regression bleibt in `tests/browser.py`. Ergebnisse stehen in [QA](QA.md).
