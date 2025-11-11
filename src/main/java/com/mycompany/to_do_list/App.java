package com.mycompany.to_do_list; // This must match your package

import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle; // <-- NEW IMPORT
import javafx.util.Duration; // <-- NEW IMPORT
import javafx.animation.FadeTransition;
import javafx.scene.control.Label;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        
        // 1. --- LOAD THE SPLASH SCREEN ---
        FXMLLoader splashLoader = new FXMLLoader(App.class.getResource("/fxml/Splash.fxml"));
        Parent splashRoot = splashLoader.load();
        
        // --- Find the text label from the FXML file ---
        Label splashText = (Label) splashRoot.lookup("#splashText");

        Scene splashScene = new Scene(splashRoot);
        
        // --- This is the correct way to add the CSS ---
        splashScene.getStylesheets().add(App.class.getResource("/fxml/style.css").toExternalForm());

        // --- NEW: Add Fade-in Animation ---
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1.5), splashText);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play(); // Play the animation
        
        // 2. --- CONFIGURE THE SPLASH STAGE ---
        Stage splashStage = new Stage();
        splashStage.setScene(splashScene);
        splashStage.initStyle(StageStyle.UNDECORATED); 
        splashStage.show();

        // 3. --- CREATE THE TIMER ---
        PauseTransition timer = new PauseTransition(Duration.seconds(3)); 
        
        timer.setOnFinished(event -> {
            // 4. --- WHEN TIMER FINISHES: HIDE SPLASH, SHOW MAIN APP ---
            splashStage.close(); 

            try {
                // CORRECTED PATH: It's just "/fxml/MainView.fxml"
                FXMLLoader mainLoader = new FXMLLoader(App.class.getResource("/fxml/TaskList.fxml"));
                Parent mainRoot = mainLoader.load();
                
                Scene mainScene = new Scene(mainRoot, 800, 600); 
                
                primaryStage.setScene(mainScene);
                primaryStage.setTitle("My TODO List");
                primaryStage.show();

            } catch (IOException e) {
                // This error is still expected! We haven't made MainView.fxml yet.
                System.out.println("MainView.fxml not found yet. That's OK.");
                e.printStackTrace();
            }
        });

        // Start the timer
        timer.play();
    }

    // This main method is needed to launch the app
    public static void main(String[] args) {
        launch();
    }
}