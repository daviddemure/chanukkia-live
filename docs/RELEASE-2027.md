# Release-Plan für Chanukka 2027

**Ziel:** Chanukkia Live steht im Dezember 2027 für Android bereit. Der erste Kerzenabend ist am Freitag, 24. Dezember. Chanukka endet am Samstag, 1. Januar 2028 mit Einbruch der Nacht. Angestrebt ist die Verfügbarkeit auf F-Droid bis zum **10. Dezember 2027**. F-Droid entscheidet über Aufnahme und Zeitpunkt. [Hebcal 2027](https://www.hebcal.com/holidays/chanukah-2027)

| Zeitraum | Arbeit | Ergebnis |
| --- | --- | --- |
| Dezember 2026 bis Februar 2027 | Regression für Chanukka 2027, einschließlich Freitag, Samstag und Jahreswechsel. Gerätetests für das schwächere Leistungsprofil vorbereiten und Ausgangswerte für eine und neun Flammen im Hoch- und Querformat festhalten. | Automatisierte Kalenderprüfung und nachvollziehbare Leistungsmessung. |
| März bis April | Die Grafik anhand der Messungen optimieren. TalkBack, große Schrift, reduzierte Bewegung, Tastaturnavigation und hebräische RTL-Darstellung prüfen. Übersetzungen und Lerntexte anhand der Befunde korrigieren; Benutzerführung, Informationsarchitektur und Onboarding optimieren und abnehmen. | Reviewfähige Korrekturen mit Tests und Vergleichswerten. |
| Mai bis 21. Juni | Einen einreichbaren Quellstand prüfen. Öffentliche Entwicklungshistorie, GPL-3.0-only, Medienlizenzen, Datenschutz, Store-Texte für sieben Sprachen und Gerätebilder abgleichen. Zwei saubere Linux-Builds mit fdroidserver vergleichen und das Rezept mit den finalen Metadaten linten. | Geprüftes Quellrevision-Paket und lokaler Einreichungsentwurf. |
| Juli bis September | Reproduzierbarkeit bei Änderungen nachprüfen. Übertragung lokaler Sicherungen, Update mit gleicher Paket-ID und gleichem Zertifikat sowie Audio und alle acht Abende auf einem physischen Android-Gerät prüfen. Bei freigegebener externer Einreichung Rückfragen von F-Droid bearbeiten. | Bestätigter Android-Teststand und dokumentierte offene Prüfpunkte. |
| Oktober bis November | Release-Kandidat festlegen und Versionscode erhöhen, falls seit dem Referenzstand eine veröffentlichte Version zu überholen ist. Frische Installation und Update, Offline-Nutzung, Kalender und Ortszeiten, Backup und Wiederherstellung sowie sieben Sprachen abnehmen. | Freigabestand mit Release-Tag, Abschlussprotokoll und sicheren Metadaten. |
| Bis 10. Dezember | Bei genehmigter Aufnahme den F-Droid-Build, die F-Droid-Signatur und die installierbare Version im offiziellen Client prüfen. Verfügbarkeit und den Starttermin für Chanukka bestätigen. | Verifizierter Veröffentlichungstermin mit Puffer bis zum ersten Abend. |

Die aktive öffentliche Entwicklung wird anhand echter Änderungen, öffentlicher Fehlermeldungen, Tests und der Git-Historie nachvollziehbar gemacht. Der Ausgangsstand wurde am 18. Dezember 2026 öffentlich. Der 21. Juni 2027 ist der geplante Prüftermin für mindestens sechs Monate aktiver öffentlicher Entwicklung. Die Regeln werden im Juni erneut geprüft. [F-Droid-Aufnahmeregeln](https://f-droid.org/docs/Inclusion_Policy/)

## Internationalisierung: sprachgerechte Lautschrift (P1)

**Anforderung vom 20. Dezember 2026:** Die drei Brachot und HaNerot Halalu erhalten jeweils eine an die Lesekonventionen der unterstützten Oberflächensprache angepasste Aussprachehilfe. Die bisher vorhandene ukrainische kyrillische Fassung wird dabei ebenfalls fachlich überprüft. Für Hebräisch bleibt der Originaltext maßgeblich; die optionale Umschrift muss verständlich und konsistent sein.

**Zieltermin:** März bis April 2027, vor der Vorbereitung der F-Droid-Einreichung.

Akzeptanzkriterien:
* Deutsch, Englisch, Französisch, Spanisch, Ukrainisch und Niederländisch nutzen jeweils geeignete Schreibkonventionen für die hebräischen Laute; die hebräische Ansicht verwendet den Originaltext und bei Bedarf eine konsistente optionale Umschrift.
* Alle vier Gebete stimmen in Zeremonie und Lernmodus überein; Sprachwechsel aktualisieren auch die Lautschrift.
* Wortlaut und tatsächliche hebräische Aussprache bleiben unverändert. Keine Änderung der bestehenden Audioaufnahmen.
* Prüfung der Lautschrift und Verständlichkeit anhand der hebräischen Originaltexte und der Aufnahmen, unter Einbeziehung sprachkundiger Personen. Automatisierte Regressionstests sichern die Darstellung und den Sprachwechsel.
* Eine einheitliche Konvention pro Sprache wird dokumentiert, unabhängig vom ausgewählten Standort; weitere regionale Varianten und Minhagim bleiben spätere Optionen.

## Internationalisierung: Niederländisch (P1)

**Anforderung vom 20. Dezember 2026:** Niederländisch (Sprachcode `nl`) wird als siebte vollständig unterstützte Sprache ergänzt.

**Zieltermin:** März bis April 2027, gemeinsam mit der sprachgerechten Lautschrift.

Akzeptanzkriterien:
* Niederländisch ist im Sprachmenü und bei niederländischer Systemsprache verfügbar.
* Vollständige Lokalisierung aller Ansichten, Einstellungen, des Lern- und Zeremonienmodus, der Wissensinhalte, Kalender- und Datumsdarstellung, Erinnerungen, Hinweise und Fehlermeldungen.
* Niederländische Übersetzungen der drei Brachot und HaNerot Halalu sowie eigene niederländische Aussprachehilfen; hebräische Originaltexte und Audioaufnahmen bleiben unverändert.
* Niederländische F-Droid-Metadaten und Store-Beschreibung vorbereiten. Sprachliche und fachliche Abnahme sowie automatisierte Regressionstests für alle sieben Sprachen.

## UI/UX und Informationsarchitektur (P1)

**Anforderung vom 20. Dezember 2026:** Die in der UI/UX-Besprechung vorgeschlagene Überarbeitung der visuellen Gestaltung und Organisation soll die App insbesondere für Erstnutzer leichter verständlich machen. Die Überarbeitung ist in den privaten Testversionen 5.0.0 und 5.0.1 weitgehend umgesetzt. Die vollständige Geräte- und Erstnutzerabnahme bleibt vor der F-Droid-Vorbereitung erforderlich.

Akzeptanzkriterien:
* Hauptnavigation mit Chanukkia, Lernen, Kalender und Wissen beibehalten; Einstellungen und Musik separat erreichbar.
* Einstellungen in Darstellung, Kerzen und Zeremonie, Animation und Betrachtung, Gebete und Traditionen, Standort und Kalender, Erinnerungen, Allgemein, Datensicherung und Über die App gliedern. Bewegungssensoren und dynamische Schatten unter Animation statt Standort einordnen.
* Leuchtermodelle, Szenen und Farbschemata mit grafischen Vorschaukarten samt eindeutiger Auswahlmarkierung statt unübersichtlicher Dropdowns anbieten. Minimalistische Darstellung und dunkles Standarddesign erhalten.
* Onboarding auf Willkommen und Sprachauswahl, freiwilligen Standort und Abschluss reduzieren. Ziel für einen Erstnutzer: erste virtuelle Kerze innerhalb von 30 Sekunden bei überspringbaren optionalen Schritten.
* Bei der ersten Zündung Schamasch und Brachot kontextbezogen erklären; Hilfe deaktivierbar gestalten. Den Betrachtungsmodus verständlich einführen.
* Lernbereich kompakt strukturieren: Stimme, Tradition, Tempo, Wiederholung, Play/Stop und Textansichten (Hebräisch, Lautschrift, Übersetzung) klar anordnen.
* Hoch- und Querformat, große Schrift, TalkBack, RTL, Touch-Ziele, Kontraste, reduzierte Bewegung und Performance prüfen. Bestehende Funktionen, Einstellungen, Daten und religiöse Inhalte erhalten.
* Gezielte Nutzertests mit Erstnutzern sowie Regressionstests und Abnahme auf physischen Android-Geräten durchführen.

### Umsetzungsstand am 20. Dezember 2026

* 5.0.0 (Code 39): neun Einstellungskategorien, visuelle Auswahlkarten für vier Designs, fünf Leuchtermodelle und vier Szenerien, überspringbares Onboarding, Einsteigerhinweise und unabhängige Lerntextfilter umgesetzt.
* 5.0.1 (Code 40): optionale kompakte Navigation unter Darstellung. Standardmäßig bleibt die untere Leiste sichtbar. Bei aktivierter Option öffnet eine kleine Drei-Punkte-Schaltfläche vorübergehend die vier vorhandenen Tabs. Auswahl, Außenberührung und Zurück schließen die Leiste; im Querformat und Betrachtungsmodus bleibt die Navigation ausgeblendet. Einstellung wird lokal gespeichert und gesichert.
* Laut lokalem QA-Protokoll: Browserregressionen einschließlich sechs Sprachen und acht Festabenden, sechs JVM-Tests, Debug-Build, Lint, Medien- und APK-Prüfung bestanden. Der Herausgeber meldet für 5.0.0 keine gefundenen Fehler. Systematische Geräteabnahme für 5.0.1, TalkBack, Android-Schriftgröße, Rotation und Erstnutzerziel stehen aus.
* Status: private Entwicklungsversion 5.0.1, kein öffentlicher App-Release. Der öffentlich baubare Quellstand bleibt 4.8.2, bis Änderungen und Medien für einen bereinigten öffentlichen Checkout geprüft sind. Sprachgerechte Lautschrift, Niederländisch und Kerzenfarben bleiben eigenständige offene Aufgaben.

## Personalisierung: Kerzenfarben (P2, Konzept offen)

**Anforderung vom 20. Dezember 2026:** Die vorhandenen weißen Kerzen sollen durch wählbare Farbvarianten ergänzt werden. Gewünscht sind insbesondere ein schönes dunkles Blau und eine bunte Zusammenstellung mit Rot, Blau, Gelb und Grün.

* Weiß als bisherige Option erhalten; einfarbige und mehrfarbige Varianten gemeinsam mit dem Herausgeber konzipieren.
* Farbpalette, Farbreihenfolge, weitere Kombinationen, Zuordnung des Schamasch und Standardauswahl vor der Umsetzung abstimmen.
* Auswahl mit visueller Vorschau in die Einstellungen integrieren. Wachs und Wachstropfen farblich passend darstellen; Flammen, Leuchtermodelle, Lichtwirkung, Zeremonienablauf und Abbrennverhalten unverändert funktionsfähig halten.
* Darstellung in hellen und dunklen Designs, allen Szenen sowie im Hoch- und Querformat prüfen. Auswahl lokal speichern, Performance und Sichtbarkeit sicherstellen.

Vorgeschlagene Priorität: P2 (optionale visuelle Erweiterung). Konkrete Zielversion und Umsetzung erst nach gemeinsamer Designabstimmung festlegen; Stabilität und F-Droid-Vorbereitung haben Vorrang.

## Vorbereitung der Einreichung im Juni

- Paket-ID `de.chanukkia.live`, GPL-3.0-only für den App-Code, dokumentierte Medienlizenzen und F-Droid-eigene Signatur bestätigen.
- Öffentliche Quellrevision im Rezept festhalten. Den Build aus einem frischen Checkout ohne private Dateien durchführen, Scanner und Metadatenprüfung ausführen und Version, APK-Hash und Reproduktionsumgebung dokumentieren.
- Datenschutzangaben samt Kontakt, Fastlane-Metadaten und offene Gerätebefunde prüfen.
- Aus der öffentlichen Historie den Zeitraum und Beispiele tatsächlicher Entwicklungsarbeit zusammenstellen. Einreichungsentwurf und Rezept lokal aufbewahren. Für eine Einreichung ist eine gesonderte Freigabe des Herausgebers erforderlich. [F-Droid-Einreichungsleitfaden](https://f-droid.org/docs/Submitting_to_F-Droid_Quick_Start_Guide/)
