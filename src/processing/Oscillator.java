package processing;

public class Oscillator {
    private String waveType = "SAW"; // SAW, SQUARE, TRIANGLE
    private double frequency = 440.0;
    private double phase = 0.0;

    public double nextSample(double sampleRate) {
        // Wiskundige berekening van de golfvorm op basis van fase en frequentie
        double sample = 0.0;
        if (waveType.equals("SAW")) {
            sample = (phase / Math.PI) - 1.0;
        }
        // Update fase
        phase += (2.0 * Math.PI * frequency) / sampleRate;
        if (phase > Math.PI) phase -= 2.0 * Math.PI;
        
        return sample;
    }

    public void setFrequency(double frequency) { this.frequency = frequency; }
    public void setWaveType(String waveType) { this.waveType = waveType; }
}
