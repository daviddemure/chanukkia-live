"""Generate four local Hebrew WAV files from checked model files and project text."""
import argparse
import hashlib
import json
from pathlib import Path
import wave

from piper_tts import PiperVoice, SynthesisConfig

MODEL_SHA256 = "83b18c0b8fad6ac00fcea5c5bdf3c1fdbec182f9eadad9f97bc423ab4e22be7d"
CONFIG_SHA256 = "109a7a2a0739061510f318d987e81c27ba81ca57c9303444298f712f71b1082c"
parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument("model_dir", type=Path)
parser.add_argument("output_dir", type=Path)
args = parser.parse_args()
args.output_dir.mkdir(parents=True, exist_ok=True)
model = args.model_dir / "he_IL-noa-medium.onnx"
config = model.with_suffix(".onnx.json")
for file, expected in ((model, MODEL_SHA256), (config, CONFIG_SHA256)):
    if hashlib.file_digest(file.open("rb"), "sha256").hexdigest() != expected:
        raise SystemExit(f"Unexpected input: {file.name}")
voice = PiperVoice.load(model, config_path=config)
parameters = SynthesisConfig(speaker_id=0, length_scale=1.08, noise_scale=0.55,
                             noise_w_scale=0.65, volume=0.82, sentence_silence=0.22)
texts = json.loads(Path(__file__).with_name("prayers-he.json").read_text(encoding="utf-8"))
for name, text in texts.items():
    path = args.output_dir / (name + ".wav")
    with wave.open(str(path), "wb") as stream:
        voice.synthesize_wav(text, stream, syn_config=parameters)
    with wave.open(str(path)) as stream:
        assert (stream.getframerate(), stream.getnchannels(), stream.getsampwidth()) == (22050, 1, 2)
        assert stream.getnframes() > 5 * stream.getframerate(), name
        print(name, round(stream.getnframes() / stream.getframerate(), 2), "s", flush=True)
