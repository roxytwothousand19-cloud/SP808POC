package processing;

import java.util.ArrayList;
import java.util.List;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;

public class AudioEngine {
    private static final int SAMPLE_RATE = 44100;
    private SourceDataLine line;
    private double frequency = 440.0;
    private double phase = 0.0;
    private boolean isPlaying = false;
    private String waveType = "Sinus"; 

    private double currentVolume = 0.0;
    private final double attackSpeed = 0.005;  
    private final double releaseSpeed = 0.002; 

    // --- DE DYNAMISCHE EFFECTEN LIJST ---
    private final List<AudioEffect> effectChain = new ArrayList<>();

    public void startAudio() {
        Thread audioThread = new Thread(() -> {
            try {
                AudioFormat format = new AudioFormat(SAMPLE_RATE, 16, 1, true, true);
                line = AudioSystem.getSourceDataLine(format);
                line.open(format, 1024); 
                line.start();

                byte[] buffer = new byte[128];

                while (true) {
                    for (int i = 0; i < buffer.length; i += 2) {
                        
                        if (isPlaying) {
                            if (currentVolume < 1.0) {
                                currentVolume += attackSpeed;
                                if (currentVolume > 1.0) currentVolume = 1.0;
                            }
                        } else {
                            if (currentVolume > 0.0) {
                                currentVolume -= releaseSpeed;
                                if (currentVolume < 0.0) currentVolume = 0.0;
                            }
                        }

                        double sample = 0;

                        if (currentVolume > 0.0) {
                            switch (waveType) {
                                case "Sinus": sample = Math.sin(phase); break;
                                case "Zaagtand (Saw)": sample = (phase / Math.PI) - 1.0; break;
                                case "Blokgolf (Square)": sample = (phase < Math.PI) ? 0.5 : -0.5; break;
                            }
                            phase += (2.0 * Math.PI * frequency) / SAMPLE_RATE;
                            if (phase > 2.0 * Math.PI) phase -= 2.0 * Math.PI;
                        } else {
                            phase = 0.0;
                        }

                        // Pas eerst het volume toe
                        sample = sample * currentVolume;

                        // --- DE EFFECTEN PIPELINE ---
                        // Stuur de sample door elk actief effect in de lijst
                        for (AudioEffect effect : effectChain) {
                            sample = effect.process(sample);
                        }

                        short pcm = (short) (sample * 32767);
                        buffer[i] = (byte) (pcm >> 8);
                        buffer[i + 1] = (byte) (pcm & 0xFF);
                    }
                    line.write(buffer, 0, buffer.length);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        audioThread.setDaemon(true);
        audioThread.setPriority(Thread.MAX_PRIORITY);
        audioThread.start();
    }

    // Methoden om effecten live toe te voegen of te verwijderen
    public void addEffect(AudioEffect effect) { this.effectChain.add(effect); }
    public void clearEffects() { this.effectChain.clear(); }

    public void noteOn(double freq) { this.frequency = freq; this.isPlaying = true; }
    public void noteOff() { this.isPlaying = false; }
    public void setWaveType(String waveType) { this.waveType = waveType; }
}
