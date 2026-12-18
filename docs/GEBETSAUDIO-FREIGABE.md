# Hebräische Audioaufnahmen

Chanukkia Live enthält die drei Brachot zur Kerzenzündung und HaNerot Halalu. Der hebräische Solltext ist in `tools/audio/prayers-he.json` hinterlegt. Die vier WAVs wurden mit [eSpeak NG 1.52.0](https://github.com/espeak-ng/espeak-ng/tree/1.52.0) und eigenen Phonemvorgaben erzeugt. Die integrierte hebräische Formantstimme trägt die Kennung `he`. Wortlaut und Aussprache wurden vor dem Release fachlich abgenommen.

Das Debian-Paket `espeak-ng 1.52.0+dfsg-5` ist die getestete Umgebung. Die vier Dateien lassen sich mit `python3 tools/audio/render_prayers_espeak.py pfad/zur/ausgabe` reproduzieren. `tests/assets.sha256` enthält die SHA-256-Werte. Der Android-Build verwendet die geprüften WAVs. Die Lizenzhinweise stehen in [NOTICE](../NOTICE.md).
