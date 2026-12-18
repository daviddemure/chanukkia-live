# Freigabe der hebräischen Gebetsaufnahmen

## Noa, unveröffentlichter Entwicklungsstand

Chanukkia Live verwendet die drei Brachot zur Kerzenzündung und HaNerot Halalu als vier offline eingebundene WAV-Dateien. Der Solltext steht in `tools/audio/prayers-he.json`. Wortlaut und Aussprache dieser konkreten Noa-Testaufnahmen wurden laut lokalem Abnahmeprotokoll am 18.12.2026 fachlich abgenommen. Die historischen WAVs aus Version 4.8.0 werden nicht veröffentlicht.

### Herkunft und Lizenz

* Modell: [Piper Hebrew Noa (medium), thewh1teagle](https://huggingface.co/thewh1teagle/piper-he-noa), Sprecher 0, Revision `23f8e06909e9a1e562a50f99df63e3785451379a`, [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
* Die Modellkarte nennt synthetische hebräische Trainingsdaten, erzeugt mit Chatterbox. Eine konkrete Referenzstimme wird darin nicht benannt.
* Der Herausgeber bestätigte am 18.12.2026 nach einem Telefonat mit dem Modellentwickler ausdrücklich, dass die Rechte an der verwendeten Referenzstimme geklärt sind und dass die mit dem Modell erzeugten Gebetsaufnahmen unter CC BY 4.0 weiterverbreitet werden dürfen, auch kommerziell. Dies dokumentiert die Auskunft des Herausgebers; eine schriftliche Erklärung des Entwicklers oder eine Benennung der Referenzstimme liegt hier nicht vor.
* Zuschreibung: Piper Hebrew Noa (medium), thewh1teagle; erzeugte Rezitationen: Chanukkia Live, CC BY 4.0. Der App-Code bleibt GPL-3.0-only. Es wird kein Sprachmodell mitgeliefert.
* Die vier Dateien sind die fachlich geprüften, bereits gerenderten Noa-Vergleichsaufnahmen. Ihre Prüfsummen sind in `tests/assets.sha256` festgehalten.

### Erzeugung

Das lokale Skript `tools/audio/render_prayers.py` beschreibt die Erzeugung mit Piper, einschließlich Sprecherkennung, Syntheseparametern und Prüfsummen von ONNX-Modell und Konfiguration. Die Synthese kann stochastisch variieren; deshalb nutzt der Android-Build die eingecheckten geprüften WAVs. Das Modell wird nur für eine gegebenenfalls spätere Neusynthese benötigt.

```bash
python3 tools/audio/render_prayers.py /pfad/zum/modell /pfad/zur/ausgabe
```

Die früher in Version 4.8.2 eingebundenen eSpeak-NG-Aufnahmen wurden aus eigenen Phonemvorgaben mit eSpeak NG 1.52.0 erzeugt und fachlich abgenommen. Sie verbleiben in der Git-Historie. Eine zusätzliche Auswahlstimme ist nicht Bestandteil dieser Änderung.

Siehe [NOTICE](../NOTICE.md) und [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
