package processing;

public class BitcrusherEffect implements AudioEffect {
    // We gebruiken volatile zodat de audio-thread dit direct overneemt van de GUI
    private volatile int bits = 16; 

    @Override
    public double process(double inputSample) {
        // 16 bits of hoger is CD-kwaliteit, dus dan doen we niks (clean geluid)
        if (bits >= 16) {
            return inputSample;
        }
        
        // Bereken hoeveel stapjes (levels) we hebben voor dit aantal bits
        // Bijvoorbeeld: 4 bits = 2^3 = 8 stappen boven en onder nul
        double steps = Math.pow(2.0, bits - 1);
        if (steps < 1.0) steps = 1.0;
        
        // Dwing de sample in de grove bit-trapjes
        double crushedSample = Math.round(inputSample * steps) / steps;
        
        return crushedSample;
    }

    public void setBits(int bits) { 
        this.bits = bits; 
    }
}
