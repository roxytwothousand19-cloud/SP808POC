# SP808Synth


src/
│
├── main/
│   └── Main.java                 # Het startpunt van de applicatie
│
├── processing/                   # De audio-engine (DSP & Logica)
│   ├── AudioEngine.java          # Beheert de audiokaart / audiostream
│   ├── SynthVoice.java           # De virtuele stem (Oscillator + Filter + Amp)
│   ├── Oscillator.java           # Genereert Saw, Square, Tri, etc.
│   ├── Filter.java               # Low-Pass, Band-Pass, High-Pass met Resonance
│   └── Envelope.java             # ADSR-generator voor Filter en Amp
│
└── gui/                          # De JavaFX Presentatielaag
    ├── MainView.java             # De complete Roland SP-808 layout (Knoppen, LCD)
    ├── DBeamWidget.java          # Het visuele component voor de D-Beam controller
    ├── FaderWidget.java          # Herbruikbare fader/knop componenten
    └── GuiController.java        # Vertaalt GUI-acties (schuifregelaars) naar audio-parameters

Virtualisation SP808