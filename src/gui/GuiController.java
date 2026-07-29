package gui;

import processing.AudioEngine;
import processing.DistortionEffect;
import processing.BitcrusherEffect;
import processing.ChorusEffect;

public class GuiController {
    private AudioEngine audioEngine;
    private DistortionEffect distortion;
    private BitcrusherEffect bitcrusher;
    private ChorusEffect chorus;

    public GuiController(AudioEngine audioEngine, DistortionEffect distortion, BitcrusherEffect bitcrusher, processing.ChorusEffect chorus) {
        this.audioEngine = audioEngine;
        this.distortion = distortion;
        this.bitcrusher = bitcrusher;
        this.chorus = chorus;
    }

    public void playNote(double frequency) { audioEngine.noteOn(frequency); }
    public void stopNote() { audioEngine.noteOff(); }
    public void changeWaveType(String waveType) { audioEngine.setWaveType(waveType); }
    public void setDistortionDrive(double drive) { distortion.setDrive(drive); }


    public void setBitcrusherBits(int bits) {
        bitcrusher.setBits(bits); 
    }

    public void setChorusMix(double mix) {
        chorus.setMix(mix);
    }
}
