package com.vibecodes.app;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.stage.Stage;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Test class for the MainApplication.
 * Uses TestFX for JavaFX testing.
 */
@ExtendWith(ApplicationExtension.class)
class MainApplicationTest {
    
    private MainApplication application;
    
    @Start
    private void start(Stage stage) throws Exception {
        application = new MainApplication();
        application.start(stage);
    }
    
    @Test
    void testApplicationInitialization() {
        assertNotNull(application, "Application should be initialized");
    }
}
