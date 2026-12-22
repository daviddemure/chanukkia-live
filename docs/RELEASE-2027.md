# Release-Plan für Chanukka 2027

**Ziel:** Chanukkia Live steht im Dezember 2027 für Android bereit. Der erste Kerzenabend ist am Freitag, 24. Dezember. Chanukka endet am Samstag, 1. Januar 2028 mit Einbruch der Nacht. Angestrebt ist die Verfügbarkeit auf F-Droid bis zum **10. Dezember 2027**. F-Droid entscheidet über Aufnahme und Zeitpunkt. [Hebcal 2027](https://www.hebcal.com/holidays/chanukah-2027)

| Zeitraum | Arbeit | Ergebnis |
| --- | --- | --- |
| Dezember 2026 bis Februar 2027 | Regression für Chanukka 2027, einschließlich Freitag, Samstag und Jahreswechsel. Gerätetests für das schwächere Leistungsprofil vorbereiten und Ausgangswerte für eine und neun Flammen im Hoch- und Querformat festhalten. Nativen Splashscreen kurzfristig umsetzen; spätere Kaltstartmessung vorbereiten. | Automatisierte Kalenderprüfung und nachvollziehbare Leistungsmessung. |
| März bis April | Die Grafik und den Startvorgang anhand der Messungen optimieren. TalkBack, große Schrift, reduzierte Bewegung, Tastaturnavigation und hebräische RTL-Darstellung prüfen. Übersetzungen und Lerntexte anhand der Befunde korrigieren; Benutzerführung, Informationsarchitektur und Onboarding optimieren und abnehmen. | Reviewfähige Korrekturen mit Tests und Vergleichswerten. |
| Mai bis 21. Juni | Einen einreichbaren Quellstand prüfen. Öffentliche Entwicklungshistorie, GPL-3.0-only, Medienlizenzen, Datenschutz, Store-Texte für sieben Sprachen und Gerätebilder abgleichen. Zwei saubere Linux-Builds mit fdroidserver vergleichen und das Rezept mit den finalen Metadaten linten. | Geprüftes Quellrevision-Paket und lokaler Einreichungsentwurf. |
| Juli bis September | Reproduzierbarkeit bei Änderungen nachprüfen. Übertragung lokaler Sicherungen, Update mit gleicher Paket-ID und gleichem Zertifikat sowie Audio und alle acht Abende auf einem physischen Android-Gerät prüfen. Bei freigegebener externer Einreichung Rückfragen von F-Droid bearbeiten. | Bestätigter Android-Teststand und dokumentierte offene Prüfpunkte. |
| Oktober bis November | Release-Kandidat festlegen und Versionscode erhöhen, falls seit dem Referenzstand eine veröffentlichte Version zu überholen ist. Frische Installation und Update, Offline-Nutzung, Kalender und Ortszeiten, Backup und Wiederherstellung sowie sieben Sprachen abnehmen. | Freigabestand mit Release-Tag, Abschlussprotokoll und sicheren Metadaten. |
| Bis 10. Dezember | Bei genehmigter Aufnahme den F-Droid-Build, die F-Droid-Signatur und die installierbare Version im offiziellen Client prüfen. Verfügbarkeit und den Starttermin für Chanukka bestätigen. | Verifizierter Veröffentlichungstermin mit Puffer bis zum ersten Abend. |

Die aktive öffentliche Entwicklung wird anhand echter Änderungen, öffentlicher Fehlermeldungen, Tests und der Git-Historie nachvollziehbar gemacht. Der Ausgangsstand wurde am 18. Dezember 2026 öffentlich. Der 21. Juni 2027 ist der geplante Prüftermin für mindestens sechs Monate aktiver öffentlicher Entwicklung. Die Regeln werden im Juni erneut geprüft. [F-Droid-Aufnahmeregeln](https://f-droid.org/docs/Inclusion_Policy/)

## Internationalisierung: sprachgerechte Lautschrift (P1)

**Anforderung vom 20. Dezember 2026:** Die drei Brachot und HaNerot Halalu erhalten jeweils eine an die Lesekonventionen der unterstützten Oberflächensprache angepasste Aussprachehilfe. Die bisher vorhandene ukrainische kyrillische Fassung wird dabei ebenfalls fachlich überprüft. Für Hebräisch bleibt der Originaltext maßgeblich; die optionale Umschrift muss verständlich und konsistent sein.

**Status am 21. Dezember 2026:** Die sprachgerechte Lautschrift ist im privaten Teststand 5.0.2 (Versionscode 41) für DE, EN, FR, ES, UK und NL sowie als optionale lateinische HE-Fassung implementiert. Der Herausgeber bestätigt die deutsche Pilotfassung, den Noa-Abgleich und die Funktion der Transliteration; weitere Sprachen wurden ohne separate persönliche Abnahme umgesetzt. Automatik, unabhängige Sprachwahl, Betonungshilfe im Lernmodus und Regressionstests sind dokumentiert. Originaltexte und Audio bleiben unverändert. Die vollständige niederländische Oberfläche fehlt weiterhin; umfassende Geräte- und Sprachabnahme bleibt offen.

Akzeptanzkriterien:
* Deutsch, Englisch, Französisch, Spanisch, Ukrainisch und Niederländisch nutzen jeweils geeignete Schreibkonventionen für die hebräischen Laute; die hebräische Ansicht verwendet den Originaltext und bei Bedarf eine konsistente optionale Umschrift.
* Alle vier Gebete stimmen in Zeremonie und Lernmodus überein; Sprachwechsel aktualisieren auch die Lautschrift.
* Wortlaut und tatsächliche hebräische Aussprache bleiben unverändert. Keine Änderung der bestehenden Audioaufnahmen.
* Prüfung der Lautschrift und Verständlichkeit anhand der hebräischen Originaltexte und der Aufnahmen, unter Einbeziehung sprachkundiger Personen. Automatisierte Regressionstests sichern die Darstellung und den Sprachwechsel.
* Eine einheitliche Konvention pro Sprache wird dokumentiert, unabhängig vom ausgewählten Standort; weitere regionale Varianten und Minhagim bleiben spätere Optionen.

## Internationalisierung: Niederländisch (P1)

**Anforderung vom 20. Dezember 2026:** Niederländisch (Sprachcode `nl`) wird als siebte vollständig unterstützte Sprache ergänzt.

**Stand 5.0.8:** Die App-Oberfläche unterstützt Niederländisch. Die neuen niederländischen Gebetsübersetzungen warten auf eine sprachliche und fachliche Abnahme.

**Status am 21. Dezember 2026:** Niederländische Aussprachehilfe bereits in 5.0.2 verfügbar; die App-Oberfläche unterstützt weiterhin sechs Sprachen. Die vollständige niederländische Lokalisierung wird als nächstes separates Arbeitspaket vorgezogen. Vorgeschlagene Zielversion: 5.0.3. Kein erneutes Erstellen der bereits implementierten Lautschrift erforderlich; automatische Auswahl bei niederländischer App-Sprache integrieren und prüfen.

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

### Fehlerkorrektur: Systemdesign (P1)

**Gemeldet am 21. Dezember 2026 für 5.0.1:** Bei gewähltem Farbschema „System“ bleibt die App dunkel, obwohl das Android-Gerät ein helles Design verwendet. Vorgeschlagene Zielversion: 5.0.4, gemeinsam mit dem Splashscreen (5.0.2 wurde für Transliteration verwendet). Ursache auf dem Gerät noch nicht bestätigt; bei der Umsetzung insbesondere das native Aktivitätstheme und die WebView-Systemfarberkennung prüfen.

Akzeptanzkriterien:
* Bei frischer Installation ohne gespeicherte Designwahl bleibt „Dunkel“ die feste App-Vorgabe, unabhängig vom Android-Gerätedesign.
* Die explizite Auswahl „System“ folgt dem tatsächlichen Android-Systemdesign (hell oder dunkel), auch bei Änderungen während der Nutzung beziehungsweise nach Wiederaufnahme und Neustart.
* Die expliziten Optionen „Hell“, „Dunkel“ und „Tiefdunkel (AMOLED)“ bleiben unabhängig vom Gerätedesign unverändert. Gespeicherte Designwahl bei Updates und Backup/Restore respektieren.
* Hauptansicht, Einstellungen, Dialoge, native Bildschirmränder und Übergang vom Splashscreen konsistent darstellen; keine sichtbaren falschen Designzustände oder weißen Zwischenbilder beim Start.
* Auf physischem Android-Gerät beide Systemzustände, Umschalten, Erstinstallation, Update, Wiederaufnahme und Rotation prüfen; automatisierte Regression der vier Designoptionen ergänzen.

Status: gemeldet, Behebung und Geräteabnahme offen.

## Globale Standortbestimmung und Kalenderpräzision (P1)

**Anforderung vom 21. Dezember 2026:** Verlässliche, weltweit standortabhängige Chanukka-Zündzeiten für Hauptansicht, Kalender und Android-Erinnerungen, unabhängig von der eingestellten App-Sprache. Der aktuelle private Stand 5.0.2 berechnet astronomische Richtwerte bereits aus Breite, Länge, Datum und gewählter IANA-Zeitzone, einschließlich südlicher Breiten. Standortvorschläge beruhen bislang auf der Gerätezeitzone, nicht auf GPS. Aachen ist ein interner Ausgangswert; ohne bestätigten Standort dürfen keine vermeintlich lokalen Zeiten angezeigt oder Erinnerungen geplant werden.

**Vorgeschlagene Zielversion:** 5.0.5 nach Niederländisch (5.0.3) und Splashscreen/Systemdesign (5.0.4). Validierung spätestens im März/April 2027 vor der F-Droid-Vorbereitung. Hohe Priorität gegenüber kosmetischen Erweiterungen.

### Arbeitspakete

* Standortwahl und Anzeige: Offene Standortbestätigung in Kalender und Hauptansicht einheitlich beachten, ausgewählten Ort und Zeitzone transparent anzeigen. Manuelle Koordinaten und Ortsauswahl erhalten; unabhängige Sprachwahl. Keine stillschweigende Bestätigung eines Standardorts.
* Optionale Geräteortung: freiwillige Standortfreigabe bei ausdrücklicher Nutzeraktion, möglichst nur im Vordergrund; manuelle Alternative bei verweigerter Berechtigung, fehlender Genauigkeit oder nicht verfügbarem Standort. Keine dauerhafte Hintergrundortung, keine Standortübermittlung oder Internetpflicht.
* Offline-Ortsdaten: weltweite, sinnvoll erweiterbare Stadtdatenbank (einschließlich Südhalbkugel) mit Koordinaten und gültigen IANA-Zeitzonen, lizenzgeprüfte Datenquellen und dokumentierte Aktualisierung. Koordinaten und Zeitzone konsistent zuordnen; bei unklarer Zuordnung bestätigen lassen statt aus der Sprache oder der Zeitzone einen exakten Standort abzuleiten.
* Kalenderlogik: alle acht lokalen Festabende, Sonnenuntergang, Nachtbeginn, Freitag-Vorlauf und Samstag-Regel anhand einer einheitlichen Berechnung darstellen. Lokale Daten, Sommerzeit, Jahreswechsel und internationale Datumsgrenze korrekt berücksichtigen; religiöse Traditionen und astronomische Näherungen klar kennzeichnen. Polarregionen oder nicht erreichbare Sonnenstände als Sonderfall ohne erfundene Zeiten behandeln; fachlich geeignete Hinweise und alternative Vorgehensweisen gesondert klären.
* Reisen und Änderungen: Orts- und Zeitzonenwechsel beim Öffnen bzw. Wiederaufnehmen erkennen, Standortvorschlag nur nach Bestätigung übernehmen; bei gewollter fester Ortswahl diese respektieren. Kalender, Countdown, aktuelle Festnacht und native Alarmplanung konsistent aktualisieren und veraltete Alarme verwerfen. Keine Hintergrundortung zur Aktualisierung erzwingen.

### Qualitätssicherung

* Reproduzierbare Tests mit mindestens Aachen/Berlin, Jerusalem, New York, Sydney, Buenos Aires und einem hohen Breitengrad; zusätzlich Standorte an der Datumsgrenze und Zeitpunkte nahe Tages- und Jahreswechsel. Unterschiedliche App-Sprachen bei identischen Koordinaten und Zeitzonen müssen dieselben Zeitpunkte ergeben.
* Alle acht Festabende mit entsprechenden lokalen Zeiten, Sommerzeitwechsel, manuelle Wahl, unbestätigten Ort, Reise/Zeitzonenwechsel, fehlende Standortberechtigung und Erinnerungen bei geschlossener App abnehmen. Kein Alarm für ungültige oder nicht berechenbare Zeiten.
* Astronomische Ergebnisse anhand unabhängiger Referenzdaten prüfen; Zündzeitregeln und Sonderfälle anhand zuverlässiger jüdischer Kalender und fachkundiger Quellen überprüfen. Toleranzen für astronomische Abweichungen vor der Abnahme festlegen, abweichende Minhagim getrennt dokumentieren. Keine feste religiöse Gültigkeit astronomischer Richtwerte behaupten.
* Akzeptanz: richtige lokale Zeit in sämtlichen betroffenen Ansichten und Erinnerungen, sprachunabhängig, offline, datenschutzfreundlich und ohne Regressionen; Geräteprüfung und dokumentierte Referenzvergleiche vor Veröffentlichung.

**Status:** geplant; keine Codeänderung oder weltweite Validierung durchgeführt.

## Personalisierung: Kerzenfarben (P2, Konzept offen)

**Anforderung vom 20. Dezember 2026:** Die vorhandenen weißen Kerzen sollen durch wählbare Farbvarianten ergänzt werden. Gewünscht sind insbesondere ein schönes dunkles Blau und eine bunte Zusammenstellung mit Rot, Blau, Gelb und Grün.

* Weiß als bisherige Option erhalten; einfarbige und mehrfarbige Varianten gemeinsam mit dem Herausgeber konzipieren.
* Farbpalette, Farbreihenfolge, weitere Kombinationen, Zuordnung des Schamasch und Standardauswahl vor der Umsetzung abstimmen.
* Auswahl mit visueller Vorschau in die Einstellungen integrieren. Wachs und Wachstropfen farblich passend darstellen; Flammen, Leuchtermodelle, Lichtwirkung, Zeremonienablauf und Abbrennverhalten unverändert funktionsfähig halten.
* Darstellung in hellen und dunklen Designs, allen Szenen sowie im Hoch- und Querformat prüfen. Auswahl lokal speichern, Performance und Sichtbarkeit sicherstellen.

Vorgeschlagene Priorität: P2 (optionale visuelle Erweiterung). Konkrete Zielversion und Umsetzung erst nach gemeinsamer Designabstimmung festlegen; Stabilität und F-Droid-Vorbereitung haben Vorrang.

## Startperformance und Splashscreen (P1/P2)

**Anforderung vom 20. Dezember 2026:** Beim Kaltstart des privaten Teststands 5.0.1 ist der schrittweise Aufbau der Benutzeroberfläche nach Beobachtung des Herausgebers ungefähr 0,5 Sekunden sichtbar. Dies ist eine subjektive Schätzung, kein Messwert. Ziel sind ein optisch hochwertiger Start und eine tatsächlich schnellere, ressourcenschonende Initialisierung.

### Vorgeschlagene Zielversionen und Prioritäten

| Arbeitspaket | Priorität | Aufwand (geschätzt) | Zielversion |
| --- | --- | --- | --- |
| Nativer Android-Splashscreen | P1 (hoch) | Gering | 5.0.4 |
| Sanfter Übergang zur fertigen Hauptansicht | P1 (hoch) | Gering | 5.0.4 |
| Kaltstartmessungen und Ursachenanalyse | P1 (hoch) | Mittel | Nach 5.0.4 (Messphase, kein eigener Release nötig) |
| Renderingoptimierung und Priorisierung der Hauptansicht | P1 (hoch) | Mittel | 5.1.0 |
| Bedarfsgerechte Initialisierung | P2 (mittel) | Mittel | 5.1.0 |
| Weiterführende WebView-Optimierung | P2 (mittel) | Mittel | 5.1.1, sofern Messbefunde dies rechtfertigen |

Versionszuordnung als aktualisierter Planungsvorschlag ab dem Transliterationstest 5.0.2; keine Festlegung anderer Arbeitspakete auf diese Versionsnummern. Splashscreen kurzfristig nach dem separaten Niederländisch-Arbeitspaket, Messphase zu einem späteren Zeitpunkt, technische Optimierung erst nach Baseline und Ursachenanalyse, möglichst bis April 2027 vor der F-Droid-Vorbereitung.

### 5.0.4: kurzfristige visuelle Verbesserung

* Nativer Android-Splashscreen mit dunklem Hintergrund passend zum Standarddesign, zentriertem vorhandenem App-Symbol und warmen goldenen Akzenten.
* Kurzer sanfter Übergang erst bei stabil dargestellter Hauptansicht beziehungsweise tatsächlichem Onboarding bei Erstinstallation; keine sichtbare Abfolge einzelner UI-Elemente, kein weißer Zwischenbildschirm.
* Keine feste Wartezeit, künstliche Verlängerung, zusätzliche Hintergrundprozesse oder unnötige Abhängigkeiten. Reduzierte Bewegung berücksichtigen. Kompatibilität mit den unterstützten Android-Versionen und sicherer Rückfall bei Ladefehlern prüfen.
* Sichtprüfung bei Kalt- und Warmstart, Erstinstallation, Update, Wiederaufnahme und Rotation; keine detaillierte Performance-Messung in dieser kurzfristigen Umsetzung. Teststand 5.0.1 als spätere Vergleichsbasis erhalten.

### Spätere Messphase und technische Optimierungen

* Nach 5.0.4: reproduzierbare Kaltstartmessungen auf unterschiedlichen physischen Android-Geräten (auch schwächerem Gerät); Vergleich von 5.0.1 und Splashscreen-Stand. TTID (Time to Initial Display) und TTFD (Time to Full Display) erfassen, tatsächliche Nutzbarkeit der Hauptansicht separat nachweisen; Splashscreen darf Werte nicht bloß optisch kaschieren. Messbedingungen, Wiederholungen und Streuung dokumentieren; tatsächliche und wahrgenommene Performance getrennt bewerten.
* 5.1.0: redundante Renderingvorgänge nach Profiling vermeiden; sichtbare Hauptansicht priorisieren. Kalender, Wissensbereich, Einstellungen und Audiodateien bedarfsgerecht initialisieren beziehungsweise laden. Kerzenanimationen und Bewegungssensoren effizient und lebenszyklusgerecht initialisieren. Erinnerungen, gespeicherte Einstellungen sowie erforderliche Daten dürfen nicht verzögert oder beeinträchtigt werden.
* 5.1.1: WebView-Start anhand der Messbefunde weiter optimieren; keine pauschalen Caches, Hintergrunddienste oder Zusatzabhängigkeiten ohne nachgewiesenen Nutzen.
* Abnahme: vor/nach jeder technischen Änderung unter vergleichbaren Bedingungen messen, TTID und TTFD sowie sichtbaren Übergang und Nutzbarkeit dokumentieren. Alle Funktionen, Offline-Nutzung, grafische Qualität, Animationen, Audio, Zugänglichkeit und Datenschutz erhalten; Regressionen verhindern. Keine ungemessenen Geschwindigkeitsversprechen.

**Status:** geplant; keine Implementierung, keine neuen Messungen. Detaillierte Performance-Messungen ausdrücklich vertagt.

## Evaluation einer nativen Rendering-Architektur (strategisch P1, operativ P2)

**Anforderung vom 20. Dezember 2026:** Ergebnisoffene Machbarkeitsstudie, ob eine native oder hybride Android-Architektur gegenüber der bestehenden Java/WebView-Anwendung langfristig messbare Vorteile bei Performance, Grafikqualität, Energieeffizienz, Bedienbarkeit und Wartbarkeit bietet. Keine beschlossene Migration. Die bisherige WebView bleibt die produktive Grundlage bis zu einer ausdrücklich genehmigten Architekturentscheidung.

### Vergleichskandidaten

* Optimierte bestehende WebView mit HTML, CSS, JavaScript und SVG als verbindliche Referenz.
* WebView mit Canvas 2D; WebGL als weiterer Web-Rendering-Kandidat.
* Kotlin mit Jetpack Compose; native Android-Canvas-Darstellung (zunächst isolierter Kotlin-Prototyp).
* Weitere GPU-beschleunigte Renderverfahren nur bei nachvollziehbarem Nutzen untersuchen. UI-Architektur und eigentlichen Renderingpfad getrennt bewerten; eine hybride Lösung mit nativem Kerzenrenderer und bestehenden WebView-Ansichten ist ausdrücklich eine Option.

### Meilensteine und Abhängigkeiten

| Meilenstein | Vorgeschlagener Zeitraum | Ergebnis / Voraussetzung |
| --- | --- | --- |
| M1: Referenz und Messkonzept | Januar bis April 2027, nachgelagert zur geplanten Startperformance-Messphase | Ausgangsstand und optimierte 5.1.x-WebView vermessen; identische Szenarien und Abnahmekriterien festlegen. |
| M2: Technische Vorauswahl | April bis Juni 2027, nur bei freien Kapazitäten | Technologien anhand APIs, unterstützter Android-Versionen, Lizenzen, Abhängigkeiten, Buildbarkeit und Entwicklungsaufwand vergleichen; Prototypumfang festlegen. |
| M3: Isolierter Machbarkeitsprototyp | Juli bis September 2027, sofern F-Droid-Arbeiten nicht beeinträchtigt werden | Kotlin/Android Canvas mit repräsentativer Chanukkia, Flammen, Wachs, Schatten und Sensorik; getrennt von der produktiven App, synthetische Testdaten, keine privaten Medien. Canvas 2D, WebGL oder weitere GPU-Verfahren nur bei begründetem Zusatznutzen prototypisch vertiefen. |
| M4: Vergleich und Architekturentscheidung | Frühestens Oktober bis November 2027, bei Release-Konflikten nach der Veröffentlichung | Reproduzierbare Benchmarks, visuelle Abnahme, Aufwandsschätzung und dokumentierter Architekturentscheid mit Empfehlung. |
| M5: Optionale Migration | Frühestens nach Freigabe und stabiler erster Veröffentlichung; mögliche Version 6.0 | Separate Beauftragung, Pilot und Migrationsplan, Datenkompatibilität, Rückfallstrategie und vollständige Regressionstests. Kein verbindlicher Release-Termin. |

Abhängigkeit: Arbeitspaket Startperformance und Splashscreen (insbesondere objektive Messung nach 5.0.4 und Optimierungen in 5.1.x). F-Droid-Vorbereitung, Stabilität, Datenschutz, religiöse Korrektheit und laufende Fehlerbehebung haben Vorrang. Bei Ressourcenknappheit Studienmeilensteine verschieben statt den Veröffentlichungspfad zu gefährden.

### Vergleichsmethodik und Bewertung

* Identischer Funktions- und Darstellungsumfang der Benchmark-Szenarien: eine und neun Flammen, mehrere Modelle und Kulissen, Hoch- und Querformat, Betrachtungsmodus, Windstöße, Sensorbewegung, realistische Wachssimulation sowie dynamische Schatten, Reflexionen und Beleuchtung. Gleichwertige Qualität, Auflösung und Animationsparameter; kein Geschwindigkeitsvorteil durch Detailreduktion.
* Auf denselben Geräten (einschließlich älterer und leistungsschwächerer Android-Geräte) unter vergleichbaren Bedingungen messen: Kalt- und Warmstart, TTID/TTFD und tatsächliche Nutzbarkeit, FPS und Framezeiten (Median, P95/P99, verfehlte Framebudgets), CPU/GPU, Speicher, Energieverbrauch und thermisches Verhalten. Mehrere Wiederholungen und Messunsicherheit dokumentieren. Startzeiten eines isolierten Renderprototyps nicht mit denen der vollständigen App gleichsetzen; hierfür gleichwertige App-Testhüllen oder getrennte Messgrößen verwenden.
* Visuell und funktional prüfen: Flammen/Wind, Wachs, Schatten/Licht, Sensorintegration, Modelle/Szenen, Bedienung und Barrierefreiheit (einschließlich RTL), Offline-Nutzung und religiös korrekter Zeremonienablauf. Bestehende Funktionen, Audio, Erinnerungen, Lernmodus, Kalender und Daten müssen bei einer späteren Migration erhalten bleiben.
* Wartbarkeit, Testbarkeit, Teamkompetenz, Entwicklungs- und langfristige Pflegekosten, APK-Größe, Abhängigkeiten, unterstützte Android-Versionen, freie Lizenzen und reproduzierbare F-Droid-Builds bewerten. Keine unnötigen Abhängigkeiten oder proprietären Pflichtdienste.
* Vor den Vergleichsmessungen konkrete, gerätebezogene Zielwerte und zulässige Regressionstoleranzen aus der Baseline ableiten und abstimmen. Nutzen muss reproduzierbar, praktisch spürbar und größer als die Messstreuung sein. Ein einzelner FPS-Wert oder das subjektive Gefühl reicht nicht.

### Entscheidungskriterien

1. **WebView beibehalten:** Wenn nach Optimierung kein relevanter und reproduzierbarer Vorteil der Kandidaten besteht oder Migrationskosten und Risiken den Nutzen überwiegen.
2. **Teilweise native Architektur:** Wenn insbesondere der Renderer von einem relevanten Vorteil profitiert, die übrigen Ansichten aber ohne Funktionsverlust in der WebView verbleiben können.
3. **Vollständig native Architektur:** Nur bei überzeugendem Gesamtnutzen gegenüber optimierter WebView und Hybridlösung, nachgewiesener visueller und funktionaler Gleichwertigkeit, akzeptabler Wartbarkeit und wirtschaftlich vertretbarem Aufwand.
4. **Studie vertagen/abbrechen:** Wenn Vergleichbarkeit, Geräteabdeckung, Lizenzkompatibilität oder Kapazität nicht gewährleistet sind.

Jede Migration setzt einen dokumentierten Architekturentscheid (ADR), ausdrückliche Freigabe des Herausgebers, Erhalt von Paket-ID, Einstellungen, Nutzerdaten und Sicherungen, Update- und Rückfallkonzept sowie vollständige Qualitäts- und F-Droid-Freigabeprüfungen voraus. Eine mögliche Version 6.0 ist ein Vorschlag, kein Versprechen und keine Bedingung für die erste F-Droid-Veröffentlichung.

**Status:** geplant; keine Prototypentwicklung, Migration, Messung oder Änderung am Programmcode beauftragt.

## Vorbereitung der Einreichung im Juni

- Paket-ID `de.chanukkia.live`, GPL-3.0-only für den App-Code, dokumentierte Medienlizenzen und F-Droid-eigene Signatur bestätigen.
- Öffentliche Quellrevision im Rezept festhalten. Den Build aus einem frischen Checkout ohne private Dateien durchführen, Scanner und Metadatenprüfung ausführen und Version, APK-Hash und Reproduktionsumgebung dokumentieren.
- Datenschutzangaben samt Kontakt, Fastlane-Metadaten und offene Gerätebefunde prüfen.
- Aus der öffentlichen Historie den Zeitraum und Beispiele tatsächlicher Entwicklungsarbeit zusammenstellen. Einreichungsentwurf und Rezept lokal aufbewahren. Für eine Einreichung ist eine gesonderte Freigabe des Herausgebers erforderlich. [F-Droid-Einreichungsleitfaden](https://f-droid.org/docs/Submitting_to_F-Droid_Quick_Start_Guide/)
