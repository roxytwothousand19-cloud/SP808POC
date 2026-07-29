package processing;

public class DistortionEffect implements AudioEffect {
    private volatile double drive = 1.0; 

    @Override
    public double process(double inputSample) {
        // Als drive 1.0 is, laten we het geluid zo clean mogelijk
        if (drive <= 1.0) {
            return inputSample;
        }

        // --- ANALOGE SOFT CLIPPING ---
        // We vermenigvuldigen de sample met de drive (input gain)
        double overdriven = inputSample * drive;
        
        // We jagen de sample door Math.tanh(). 
        // Dit zorgt voor een vloeiende, S-vormige afronding van de golfvorm.
        // Hoe harder de input, hoe meer de golf warm wordt platgedrukt (verzadiging).
        double outputSample = Math.tanh(overdriven);
        
        // Omdat tanh() het volume iets kan dempen bij extreme drive, 
        // compenseren we het volume een klein beetje om de 'punch' te behouden.
        return outputSample * 1.2; 
    }

    public void setDrive(double drive) { 
        this.drive = drive; 
    }
}
