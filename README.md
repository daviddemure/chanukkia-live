# Chanukkia Live

Chanukkia Live begleitet die acht Chanukka-Abende mit einer virtuellen Chanukkia, einem Kalender, einem Übungsmodus und lokal gespeicherten Gebetsaufnahmen. Die App arbeitet offline und unterstützt sechs Sprachen. Die virtuelle Chanukkia dient dem Lernen.

## Entwicklung

Der [Release-Plan für Chanukka 2027](docs/RELEASE-2027.md) enthält den Entwicklungsfahrplan und die Vorbereitung für F-Droid.

**Entwicklungsstand (21. Dezember 2026):** Der neueste private Teststand ist 5.0.2 (Code 41) mit sprachgerechter Lautschrift und den bisherigen UX-Verbesserungen. Niederländische Lautschrift ist vorhanden, die vollständige niederländische Oberfläche ist als nächster Schritt geplant. Der öffentliche Quellstand ist weiterhin 4.8.2. Fortschritt und ausstehende Abnahmen sind im [Versionsverlauf](CHANGELOG.md) und im Release-Plan dokumentiert. Die privaten Test-APKs sind keine öffentlichen Releases.

## Lokal bauen

Chanukkia Live 4.8.2 verwendet die Paket-ID `de.chanukkia.live`, Java 17, Android-Plattform 36 und Build Tools 36.0.0. Der mitgelieferte Gradle-Wrapper verwendet Gradle 9.3.1 mit Android Gradle Plugin 9.1.1.

```bash
./gradlew assembleDebug testDebugUnitTest lintDebug assembleRelease bundleRelease
python3 tests/verify_assets.py app/build/outputs/apk/release/app-release-unsigned.apk
```

Die Debug-App hat die getrennte Paket-ID `de.chanukkia.live.fdroidtest`. Die vorgefertigten Audiodateien gehören zum regulären Checkout. Der Build lädt keine Sprachmodelle. Reproduzierbarkeitsprüfungen liefen lokal mit fdroidserver 2.4.2 unter Debian 13.8 und Eclipse Temurin 17.0.21.1+2.

Der Browser-Regressionslauf benötigt Python, Playwright und Chrome. Start mit `python3 tests/browser.py`.

## Lizenzen und Datenschutz

[GPL-3.0-only](LICENSE) für den App-Code. Die Lizenzhinweise für Icon, Musik, Gebetsaufnahmen und Gradle-Wrapper stehen in [NOTICE](NOTICE.md). Die Aufnahmequellen und die Reproduktion stehen im [Audioprotokoll](docs/GEBETSAUDIO-FREIGABE.md). Die [Datenschutzinformationen](docs/PRIVACY.md) beschreiben die lokalen Daten und Berechtigungen.
