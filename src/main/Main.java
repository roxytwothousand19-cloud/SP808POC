package main;

import processing.AudioEngine;
import processing.DistortionEffect;
import processing.BitcrusherEffect;
import processing.ChorusEffect; // Importeer het nieuwe effect
import gui.GuiController;
import gui.MainView;
import javafx.application.Application;

public class Main {
    //1607a2c73db2b8144d5f986005417e616211e7a3
    public static void main(String[] args) {
        AudioEngine audioEngine = new AudioEngine();
        
        DistortionEffect distortion = new DistortionEffect();
        BitcrusherEffect bitcrusher = new BitcrusherEffect();
        ChorusEffect chorus = new ChorusEffect(); // 1. Maak de chorus aan
        
        // 2. Voeg toe aan de keten (de volgorde bepaalt de sound!)
        audioEngine.addEffect(distortion);
        audioEngine.addEffect(bitcrusher);
        audioEngine.addEffect(chorus); // Chorus als laatste voor maximale breedte
        
        audioEngine.startAudio();

        // 3. Geef mee aan de controller
        GuiController controller = new GuiController(audioEngine, distortion, bitcrusher, chorus);
        MainView.setController(controller);
        
        Application.launch(MainView.class, args);
    }
}
