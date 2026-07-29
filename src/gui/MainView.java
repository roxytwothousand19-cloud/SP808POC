package gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainView extends Application {
    private static GuiController controller;

    public static void setController(GuiController guiController) {
        controller = guiController;
    }

    @Override
    public void start(Stage primaryStage) {
        VBox mainLayout = new VBox(15); 
        mainLayout.setStyle("-fx-padding: 15;");

        // 1. Golfvorm Selector
        ComboBox<String> waveSelector = new ComboBox<>();
        waveSelector.getItems().addAll("Sinus", "Zaagtand (Saw)", "Blokgolf (Square)");
        waveSelector.setValue("Sinus");
        waveSelector.setOnAction(e -> controller.changeWaveType(waveSelector.getValue()));

        // 2. FX Sliders Layout
        VBox fxLayout = new VBox(10);
        
        // Distortion Slider (van 1.0 tot 10.0)
        Label distLabel = new Label("Distortion Drive: 1.0");
        Slider distSlider = new Slider(1.0, 10.0, 1.0);
        distSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            distLabel.setText(String.format("Distortion Drive: %.1f", newVal));
            controller.setDistortionDrive(newVal.doubleValue());
        });

        // Bitcrusher Slider (van 2 tot 16 bits, omgekeerd: minder bits = ranziger)
        Label crushLabel = new Label("Bitcrusher Resolution: 16-bit (Clean)");
        Slider crushSlider = new Slider(2, 16, 16);
        crushSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            int currentBits = newVal.intValue(); // Haal het hele getal op (bijv. 4 in plaats van 4.23)
            if (currentBits >= 16) {
                crushLabel.setText("Bitcrusher Resolution: 16-bit (Clean)");
            } else {
                crushLabel.setText("Bitcrusher Resolution: " + currentBits + "-bit");
            }
            
            // Stuur het hele getal door naar de controller
            controller.setBitcrusherBits(currentBits); 
        });

        // Chorus Slider (van 0.0 tot 1.0)
        Label chorusLabel = new Label("Chorus Mix: 0% (Off)");
        Slider chorusSlider = new Slider(0.0, 1.0, 0.0);
        chorusSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            chorusLabel.setText(String.format("Chorus Mix: %.0f%%", newVal.doubleValue() * 100));
            controller.setChorusMix(newVal.doubleValue());
        });

        fxLayout.getChildren().addAll(waveSelector, distLabel, distSlider, crushLabel, crushSlider, chorusLabel, chorusSlider);

        // 3. Toetsenbord (Zelfde als voorheen)
        Pane keyboardPane = new Pane();
        keyboardPane.setPrefSize(420, 150);

        String[] whiteNotes = {"C", "D", "E", "F", "G", "A", "B", "C2"};
        double[] whiteFreqs = {261.63, 293.66, 329.63, 349.23, 392.00, 440.00, 493.88, 523.25};
        int whiteKeyWidth = 50;

        for (int i = 0; i < whiteNotes.length; i++) {
            Button wKey = new Button(whiteNotes[i]);
            wKey.setPrefSize(whiteKeyWidth, 150);
            wKey.setLayoutX(i * (whiteKeyWidth + 2));
            wKey.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-text-fill: black;");
            double freq = whiteFreqs[i];
            wKey.setOnMousePressed(e -> controller.playNote(freq));
            wKey.setOnMouseReleased(e -> controller.stopNote());
            keyboardPane.getChildren().add(wKey);
        }

        String[] blackNotes = {"C#", "D#", "F#", "G#", "A#"};
        double[] blackFreqs = {277.18, 311.13, 369.99, 415.30, 466.16};
        int[] blackPositions = {0, 1, 3, 4, 5};
        int blackKeyWidth = 32;

        for (int i = 0; i < blackNotes.length; i++) {
            Button bKey = new Button(blackNotes[i]);
            bKey.setPrefSize(blackKeyWidth, 95);
            double xPos = (blackPositions[i] * (whiteKeyWidth + 2)) + (whiteKeyWidth - (blackKeyWidth / 2.0));
            bKey.setLayoutX(xPos);
            bKey.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-font-size: 10px;");
            double freq = blackFreqs[i];
            bKey.setOnMousePressed(e -> controller.playNote(freq));
            bKey.setOnMouseReleased(e -> controller.stopNote());
            keyboardPane.getChildren().add(bKey);
        }

        mainLayout.getChildren().addAll(fxLayout, keyboardPane);

        Scene scene = new Scene(mainLayout, 450, 450); 
        primaryStage.setTitle("Roland SP-808 Virtual Synth - FX Control");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
