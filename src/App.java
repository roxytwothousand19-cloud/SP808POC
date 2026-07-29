import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application{
    @Override
    public void start(Stage primaryStage) throws Exception {
        // 1. Maak een knop aan
        Button btn = new Button("Klik op mij!");
        
        // 2. Maak een lay-out (root) en voeg de knop toe
        StackPane root = new StackPane();
        root.getChildren().add(btn);
        
        // 3. Maak de Scene aan met de lay-out en bepaal de grootte (breedte, hoogte)
        Scene scene = new Scene(root, 400, 300);
        
        // 4. Koppel de Scene aan de Stage en geef het een titel
        primaryStage.setTitle("Mijn Eerste JavaFX App");
        primaryStage.setScene(scene);
        
        // 5. Toon het venster
        primaryStage.show();
    }

    public static void main(String[] args) {
        // Dit start de JavaFX-applicatie op
        launch(args);
    }
}
