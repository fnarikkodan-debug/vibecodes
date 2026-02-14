package com.vibecodes.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Main application class for the VibeCodes Desktop Application.
 * This class serves as the entry point and initializes the JavaFX application.
 */
public class MainApplication extends Application {
    
    private static final Logger logger = LoggerFactory.getLogger(MainApplication.class);
    
    @Override
    public void start(Stage stage) throws IOException {
        logger.info("Starting VibeCodes Desktop Application");
        
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("/fxml/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        
        // Apply CSS styling
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        
        stage.setTitle("VibeCodes Desktop Application");
        stage.setScene(scene);
        stage.setMinWidth(600);
        stage.setMinHeight(400);
        
        stage.show();
        
        logger.info("Application started successfully");
    }
    
    /**
     * Main method - entry point for the application.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}
