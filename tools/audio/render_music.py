"""Render three instrumental tracks from score data and additive synthesis."""
import argparse
from pathlib import Path
import subprocess
import wave

import imageio_ffmpeg
import numpy as np

RATE = 44100
# No. 10 in Idelsohn, Jewish Music: Its Historical Development (1929).
# MIDI notes in F major, with durations in quarter-note beats.
MAOZ = (
    (65,1), (60,1), (65,1), (70,1),
    (69,1), (67,1), (65,1.5), (72,.5),
    (72,1), (74,1), (67,1), (70,.5), (70,.5),
    (69,1), (67,1), (65,2),
)
SECOND = (
    (72,1.5), (72,.5), (74,1), (76,1),
    (77,2), (72,2),
    (77,1), (76,1), (74,1), (72,1),
    (72,.5), (70,.5), (69,.5), (70,.5), (67,2),
    (69,.5), (67,.5), (69,.5), (70,.5), (72,1.5), (74,.5),
    (72,.5), (70,.5), (69,.5), (67,.5), (65,1.5), (65,.5),
    (65,1), (60,1), (70,1), (69,1), (67,2), (65,2),
)
F, C7, Dm, Bb, Gm, Am = (
    (41,53,57,60), (36,52,55,58), (38,53,57,62),
    (46,53,58,62), (43,55,58,62), (45,52,57,60),
)
HARMONY = [F,C7,F,C7,F,C7,F,C7,F,C7,Dm,C7,Bb,C7,F,F]


def note(buffer, onset, duration, midi, level, pan, voice):
    start = round(onset * RATE)
    length = min(len(buffer)-start, round((duration+1.5)*RATE))
    if length <= 0:
        return
    t = np.arange(length) / RATE
    f = 440 * 2 ** ((midi-69)/12)
    ph = 2*np.pi*f*t
    if voice == "piano":
        signal = (np.sin(ph)*np.exp(-1.5*t) +
                  .26*np.sin(2.001*ph)*np.exp(-4*t) +
                  .13*np.sin(3.008*ph)*np.exp(-7*t) +
                  .07*np.sin(4.012*ph)*np.exp(-10*t))
        attack, release = .012, .36
    elif voice == "bell":
        signal = (.7*np.sin(ph)*np.exp(-1.7*t) +
                  .15*np.sin(2.76*ph)*np.exp(-4.3*t) +
                  .12*np.sin(2*ph)*np.exp(-3.2*t))
        attack, release = .02, .8
    else:
        signal = (.52*np.sin(ph)+.32*np.sin(ph*1.0018+.14*np.sin(2*np.pi*4.6*t))
                  +.12*np.sin(2*ph)+.035*np.sin(3*ph))
        attack, release = .52, .9
    envelope = np.minimum(1,t/attack) * np.exp(-np.maximum(t-duration,0)/release)
    signal *= envelope * level
    for ch, gain in enumerate((np.sqrt((1-pan)/2), np.sqrt((1+pan)/2))):
        buffer[start:start+length,ch] += signal * gain


def arrangement(ambient):
    beat = 60/(60 if ambient else 82)
    intro = 8 if ambient else 4
    melody = MAOZ + MAOZ + SECOND
    buffer = np.zeros((round((intro+64+6)*beat*RATE),2))
    seq = [F] * (intro//4) + HARMONY + [F]
    for index,chord in enumerate(seq):
        at = (index*4+.08)*beat
        note(buffer,at,3.8*beat,chord[0],.10,-.18,"pad" if ambient else "piano")
        for idx,midi in enumerate(chord[1:]):
            note(buffer,at+.08*idx,3.8*beat,midi,.041,(idx-1)*.45,"pad")
            if not ambient:
                note(buffer,at+(idx+.45)*beat,beat,midi,.09,(idx-1)*.48,"piano")
    marker = intro
    for midi,beats in melody:
        at=(marker+.06)*beat
        note(buffer,at,beats*beat*.93,midi,.25,.12,"bell" if ambient else "piano")
        if ambient:
            note(buffer,at+.22,beats*beat,midi+12,.038,-.32,"bell")
        marker += beats
    return buffer


def meditation():
    beat = 1.04
    harmony = [
        (48,55,60,64,67), (45,52,57,60,64), (41,48,53,57,60), (43,50,55,60,62),
        (48,55,59,64,67), (40,47,52,55,62), (41,48,53,57,64), (48,55,60,64,72),
    ]
    buffer = np.zeros((round(56*beat*RATE),2))
    for index,chord in enumerate(harmony):
        at=(index*6+.08)*beat
        note(buffer,at,5.8*beat,chord[0],.11,-.22,"pad")
        note(buffer,at+.24,5.5*beat,chord[2],.062,.22,"pad")
        order = (1,3,2,4,3) if index%2==0 else (2,1,3,4,2)
        for t,j in zip((.1,1.25,2.1,3.4,4.6),order):
            note(buffer,at+t*beat,1.0*beat,chord[j],.16,(j-2.5)*.24,"piano")
        note(buffer,at+3.45*beat,1.45*beat,chord[4]+12,.04,.48,"bell")
    return buffer


def save(name, signal, output):
    # Quiet stereo ambience and click-free loop boundaries.
    for delay,gain in ((.079,.12),(.153,.09),(.237,.06)):
        samples=round(delay*RATE)
        signal[samples:] += gain*signal[:-samples,::-1].copy()
    fade = round(.75*RATE)
    signal[:fade] *= np.linspace(0,1,fade)[:,None]
    signal[-fade:] *= np.linspace(1,0,fade)[:,None]
    peak = np.max(np.abs(signal))
    signal *= .64/peak
    raw = output / (name+"-master.wav")
    with wave.open(str(raw),"wb") as stream:
        stream.setparams((2,2,RATE,0,"NONE","not compressed"))
        stream.writeframes(np.rint(signal*32767).astype("<i2").tobytes())
    subprocess.run([imageio_ffmpeg.get_ffmpeg_exe(),"-hide_banner","-loglevel","error",
                    "-y","-i",str(raw),"-c:a","aac","-b:a","112k","-movflags","+faststart",
                    str(output/(name+".m4a"))],check=True)
    print(name,round(len(signal)/RATE,2),"s",flush=True)


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument("output",type=Path)
    args=parser.parse_args()
    args.output.mkdir(parents=True,exist_ok=True)
    for name,signal in (("maoz-tzur",arrangement(False)),
                        ("maoz-ambient",arrangement(True)),
                        ("light-meditation",meditation())):
        save(name,signal,args.output)


if __name__ == "__main__":
    main()
