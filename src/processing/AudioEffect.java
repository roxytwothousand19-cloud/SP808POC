package processing;

public interface AudioEffect {
    // Deze methode krijgt een sample binnen, bewerkt hem, en geeft de bewerkte sample terug
    double process(double inputSample);
}
