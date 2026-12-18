"""Render the reviewed Hebrew prayer WAVs with eSpeak NG 1.52.0 (native Hebrew)."""
import argparse
from array import array
import json
from pathlib import Path
import subprocess
import sys
import tempfile
import wave

CHANNELS = 1
SAMPLE_WIDTH = 2
SAMPLE_RATE = 22050
TRAILING_SILENCE = round(0.23 * SAMPLE_RATE)

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument("output", type=Path, help="directory for the four generated WAV files")
args = parser.parse_args()
args.output.mkdir(parents=True, exist_ok=True)
phonemes = json.loads(Path(__file__).with_name("prayers-espeak-phonemes.json").read_text(encoding="utf-8"))

with tempfile.TemporaryDirectory() as work:
    part_path = Path(work) / "part.wav"
    for name, phrases in phonemes.items():
        samples = array("h")
        for phrase in phrases:
            subprocess.run(
                ["espeak-ng", "-v", "he", "-s", "132", "-p", "44", "-a", "85",
                 "-w", str(part_path), f"[[{phrase}]]"],
                check=True,
            )
            with wave.open(str(part_path), "rb") as stream:
                if (stream.getnchannels(), stream.getsampwidth(), stream.getframerate()) != (
                    CHANNELS, SAMPLE_WIDTH, SAMPLE_RATE
                ):
                    raise ValueError(f"Unexpected audio format in {name}")
                part = array("h")
                part.frombytes(stream.readframes(stream.getnframes()))
            if sys.byteorder == "big":
                part.byteswap()
            last = max(index for index, sample in enumerate(part) if abs(sample) > 50)
            samples.extend(part[:last + 1])
            samples.extend([0] * TRAILING_SILENCE)
        if sys.byteorder == "big":
            samples.byteswap()
        with wave.open(str(args.output / f"{name}.wav"), "wb") as stream:
            stream.setparams((CHANNELS, SAMPLE_WIDTH, SAMPLE_RATE, 0, "NONE", "not compressed"))
            stream.writeframes(samples.tobytes())
