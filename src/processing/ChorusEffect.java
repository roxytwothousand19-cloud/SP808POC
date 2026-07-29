package processing;

public class ChorusEffect implements AudioEffect {
    private static final int SAMPLE_RATE = 44100;
    
    // Circulaire buffer om de audio in te bewaren voor de vertraging
    private final double[] delayBuffer = new double[44100];
    private int writeIndex = 0;

    // Instellingen voor de Chorus (volatile voor live GUI-aansturing)
    private volatile double mix = 0.0;       // 0.0 = clean, 1.0 = maximaal chorus effect
    private volatile double rate = 1.5;     // Snelheid van de zweving in Hz (LFO)
    private volatile double depth = 0.002;  // Diepte van de zweving (2 milliseconden)

    private double lfoPhase = 0.0;

    @Override
    public double process(double inputSample) {
        // Als de mix op 0 staat, doen we niets (spaart processor)
        if (mix <= 0.0) {
            return inputSample;
        }

        // 1. Sla de huidige sample op in de buffer
        delayBuffer[writeIndex] = inputSample;

        // 2. Bereken de LFO (Low Frequency Oscillator) waarde tussen -1.0 en 1.0
        double lfoValue = Math.sin(lfoPhase);
        
        // Update de LFO fase voor de volgende sample
        lfoPhase += (2.0 * Math.PI * rate) / SAMPLE_RATE;
        if (lfoPhase > 2.0 * Math.PI) lfoPhase -= 2.0 * Math.PI;

        // 3. Bereken de variërende vertragingstijd (gemiddeld 20ms vertraging + de LFO schommeling)
        double averageDelaySamples = 0.020 * SAMPLE_RATE; // 20 ms
        double delaySamples = averageDelaySamples + (lfoValue * depth * SAMPLE_RATE);

        // 4. Bepaal waar we moeten lezen in de buffer
        double readIndex = writeIndex - delaySamples;
        if (readIndex < 0) {
            readIndex += delayBuffer.length;
        }

        // Simpele lineaire interpolatie voor een vloeiend verloop tussen samples (voorkomt gekraak)
        int indexA = (int) readIndex;
        int indexB = (indexA + 1) % delayBuffer.length;
        double fraction = readIndex - indexA;
        double delayedSample = delayBuffer[indexA] * (1.0 - fraction) + delayBuffer[indexB] * fraction;

        // 5. Update de schrijf-index van de circulaire buffer
        writeIndex = (writeIndex + 1) % delayBuffer.length;

        // 6. Mix het originele (droge) geluid met het vertraagde (natte) geluid
        return (inputSample * (1.0 - (mix * 0.5))) + (delayedSample * (mix * 0.5));
    }

    public void setMix(double mix) { this.mix = mix; }
    public void setRate(double rate) { this.rate = rate; }
}
