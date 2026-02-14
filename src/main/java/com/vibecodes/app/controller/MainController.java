package com.vibecodes.app.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Controller for the main view of the application.
 * Handles user interactions and UI logic.
 */
public class MainController {
    
    private static final Logger logger = LoggerFactory.getLogger(MainController.class);
    
    @FXML
    private void handleGetStarted() {
        logger.info("Get Started button clicked");
        showAlert("Get Started", "Ready to begin your journey with VibeCodes!");
    }
    
    @FXML
    private void handleSettings() {
        logger.info("Settings button clicked");
        showAlert("Settings", "Settings functionality will be implemented soon.");
    }
    
    /**
     * Shows an information alert dialog.
     * @param title the dialog title
     * @param message the dialog message
     */
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
