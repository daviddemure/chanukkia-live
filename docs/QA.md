# Qualitätssicherung für Chanukkia Live 5.0.8

## Build und Browser

- `gradlew.bat --offline assembleDebug assembleDebugAndroidTest testDebugUnitTest lintDebug assembleRelease bundleRelease` baute die Debug-APK, das Instrumentierungspaket, die unsignierte Release-APK und das AAB. Drei JVM-Tests bestanden. Lint meldete null Fehler und drei Warnungen zu Manifestattributen und zur Iconform.
- `python tests/verify_assets.py` bestätigte die gebündelten Medien in beiden APKs und im AAB. Die Prüfung mit `apksigner verify` bestätigte die Debug-Signatur. `zipalign -c -P 16 4` bestätigte die Ausrichtung der Release-APK. `aapt dump badging` bestätigte Paket-ID `de.chanukkia.live`, Version 5.0.8 und Versionscode 47.
- Die vier Playwright-Läufe `tests/browser.py`, `tests/appearance.py`, `tests/components.py` und `tests/adaptive.py` prüften sieben Oberflächensprachen, die sichtbare App-Version, die acht Festabende 2026 und 2027, Schabbat, den Jahreswechsel, Sicherungen und sieben Audiodateien. Sie deckten außerdem Kontraste, Touch-Ziele, Rechts-nach-links-Navigation und adaptive Layouts bei vergrößerter Schrift ab.

## Android-16-Emulator

- `appearance`, `components` und `adaptive` bestanden mit dem finalen Build. Geprüft wurden Android-Systemfarben, OLED, der gespeicherte Akzent, Audio-Steuerung, das Teilen-Menü für ein erzeugtes PNG, 200 Prozent Systemschrift, eine simulierte Kameraaussparung und der RTL-Fokus.
- `quick` bestand mit dem finalen Build in 248 Sekunden. Der Test prüfte unter anderem die acht Festabende, die Trennung von Übungsmodus und Archiv, Backup und Wiederherstellung, Drehung und Grußkartenvorschau. Die optionalen Screenshots wurden im Headless-Lauf nur teilweise erfasst.

## Offene manuelle Prüfungen

- Darstellung, Android-Systemfarben und Freigabe über das Teilen-Menü auf weiteren Android-Versionen und Hersteller-WebViews testen. Den Akzent-Rückfall auf Android 7–11 prüfen.
- Farbwähler, hebräische Gebetstexte und Symbolbuttons mit TalkBack und vergrößerter Schrift auf physischen Geräten prüfen.
- Niederländische Gebetsübersetzungen sowie die französische und spanische Fassung von HaNerot Halalu sprachlich und fachlich prüfen.
