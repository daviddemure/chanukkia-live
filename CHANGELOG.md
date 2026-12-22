# Versionsverlauf

## 5.0.8 · Code 47 · Designsystem 2.0

- Einheitliche UI-Tokens, warme Messing-Markenfarben, eigenständige Gebetsstile und OLED-Design.
- Separat speicherbare Akzentwahl mit Android-Systemfarbe, neun Vorgaben, Farbwähler und interaktiver Vorschau.
- Einheitliche Buttons, Symbolik, Touch-Flächen, Dialoge und Navigation. Play und Stop stehen auch bei HaNerot Halalu an der Überschrift. Grußkarten lassen sich über die Android-Teilen-Auswahl weitergeben.
- Adaptive Layouts für schmale Smartphones, größere Displays und vergrößerte Systemschrift. Auswahlwerte und lange Beschriftungen brechen um.
- Niederländische Oberfläche ergänzt und vorhandene Sprachen nachgeführt. Hebräische Ansichten verwenden RTL mit stabiler physischer Kerzenreihenfolge.

Die Einträge 5.0.0 bis 5.0.2 dokumentieren frühere private Teststände.

## 5.0.2 (Code 41), privater Transliterationstest

* Sprachspezifische Lautschrift für vier Gebete in DE, EN, FR, ES, UK und NL sowie optionale lateinische HE-Fassung; hebräische Originaltexte und Audioassets unverändert.
* Optionale Auswahl unabhängig von der Oberflächensprache, Auto folgt der App-Sprache; Betonungshilfe im Lernmodus, lokale Speicherung und Backup.
* Deutsche Pilotfassung und Noa-Abgleich vom Herausgeber bestätigt; weitere Fassungen ohne gesonderte persönliche Abnahme umgesetzt. Browser-, Debug-Build-, JVM- und APK-Prüfungen laut lokalem QA-Protokoll bestanden.
* Niederländische Oberfläche, Splashscreen und Systemdesign-Korrektur stehen noch aus; private Testversion, vollständige Geräteabnahme offen.

## 5.0.1 (Code 40), privater Navigationstest

* Unter Darstellung optional ausblendbare untere Navigationsleiste; standardmäßig bleibt sie sichtbar. Eine Drei-Punkte-Schaltfläche öffnet die bestehenden vier Tabs temporär. Auswahl, Außenberührung, Escape und Zurück schließen die Leiste.
* Im Querformat und Betrachtungsmodus bleiben Leiste und Schaltfläche ausgeblendet. Lokale Speicherung und Sicherung, sechs Sprachen einschließlich RTL.
* Laut lokalem QA-Protokoll Browserregressionen, sechs JVM-Tests, Debug-Build, Lint, Medienprüfung und APK-Prüfung bestanden. Physische Geräteabnahme und TalkBack stehen aus.

## 5.0.0 (Code 39), privater UX-Teststand

* Neun Einstellungskategorien, übersichtlichere Suche, grafische Auswahlkarten für Designs, Leuchter und Szenerien.
* Überspringbare dreistufige Ersteinrichtung mit freiwilligem Standort, Einsteigerhinweise und Erklärung des Betrachtungsmodus.
* Lerntextfilter für Hebräisch, Lautschrift und Übersetzung; vorhandene Audiofunktionen erhalten.
* Browser- und Buildtests laut lokalem QA-Protokoll bestanden. Der Herausgeber meldet keine gefundenen Fehler; systematische Erstnutzer- und Barrierefreiheitsabnahme offen.


## 4.8.2 · Code 28 · lokaler Release-Kandidat

- Vier fachlich abgenommene Gebetsaufnahmen mit eSpeak NG und dokumentierter Erzeugung.
- Eigenes CC0-Icon mit neun Lichtern.
- Paket-ID de.chanukkia.live und GPL-3.0-only für den App-Code festgelegt.

## 4.8.2-fdroid-test · Code 27 · lokaler Teststand

- Zwei eigens gerenderte Maoz-Tzur-Fassungen, neue Lichtermeditation und vier neu synthetisierte hebräische Gebete.
- Quellenangaben in der App, Medienprüfsummen und getrennte Test-Paket-ID ergänzt.

## 4.8.1 · Code 26 · 17.12.2026 · lokaler Teststand

- Native Android-Hülle und Gradle-Build rekonstruiert, Ziel-API von 32 auf 36 angehoben. Minimum bleibt 24.
- Bestehende Oberfläche mit sechs Sprachen, Gebeten, Musik, Wachssimulation und Licht übernommen. Eigene Debug-ID zum Schutz bestehender Installationen.
- Offline-Zugriff beschränkt, Zurück-Navigation, Rotation und Lebenszyklus umgesetzt. Haptik kann VIBRATE verwenden.
- Medienprüfung, Browser-, JVM- und Android-Tests sowie Store- und CI-Entwürfe ergänzt.

## 4.8.0 · Code 25 · Referenz

Ukrainische Ausgabe der WebView-App. Quellbasis durch bytegleichen Vergleich der APK-Ressourcen gesichert. Native Quellen und alter privater Signierschlüssel fehlen. Frühere Versionen liegen nur in Auszügen vor. Keine nachträglich erfundenen Releases.
