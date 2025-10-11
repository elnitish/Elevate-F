package org.elevate.elevategui.common.fxmlcontrollers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class LeftSidebarController {
    @FXML
    private VBox container;

    @FXML
    private Button dashboardButton;

    @FXML
    private Button fnaButton;

    @FXML
    private Button inscButton;

    @FXML
    private Button crmButton;

    @FXML
    private Button hrButton;

    @FXML
    private Button settingsButton;

    // Track the currently active button
    private Button currentActiveButton;

    public VBox getContainer() {
        return container;
    }

    public Button getDashboardButton() {
        return dashboardButton;
    }

    public Button getFnaButton() {
        return fnaButton;
    }

    public Button getInscButton() {
        return inscButton;
    }

    public Button getCrmButton() {
        return crmButton;
    }

    public Button getHrButton() {
        return hrButton;
    }

    public Button getSettingsButton() {
        return settingsButton;
    }

    @FXML
    private void initialize() {
        // Set up event handlers for navigation buttons
        fnaButton.setOnAction(e -> navigateToScene("fxml/fna/FnaMainScene.fxml"));
        crmButton.setOnAction(e -> navigateToScene("fxml/crm/CrmScene.fxml"));
        inscButton.setOnAction(e -> navigateToScene("fxml/insc/InscScene.fxml"));
        
        // Set initial active button based on current scene
        setInitialActiveButton();
    }

    private void navigateToScene(String fxmlPath) {
        try {
            // Get the current stage
            Stage stage = (Stage) fnaButton.getScene().getWindow();
            
            // Load the new FXML file
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/org/elevate/elevategui/" + fxmlPath));
            Scene scene = new Scene(fxmlLoader.load());
            
            // Apply the same stylesheet
            scene.getStylesheets().add(getClass().getResource("/org/elevate/elevategui/css/styles.css").toExternalForm());
            
            // Set the new scene
            stage.setScene(scene);
            stage.setMaximized(true);
            
            // Update active button after scene is loaded
            updateActiveButtonFromPath(fxmlPath);

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error loading scene: " + fxmlPath);
        }
    }

    private void setActiveButton(Button activeButton) {
        // Remove active style from current active button
        if (currentActiveButton != null) {
            currentActiveButton.getStyleClass().remove("active");
        }
        
        // Add active style to new active button
        if (activeButton != null) {
            activeButton.getStyleClass().add("active");
            currentActiveButton = activeButton;
        }
    }

    private void setInitialActiveButton() {
        // Determine which button should be active based on the current scene
        // This will be called when the sidebar is first loaded
        try {
            // For now, we'll set FNA as default since that's what the app starts with
            // This will be updated when navigation occurs
            setActiveButton(fnaButton);
        } catch (Exception e) {
            // If we can't determine the current scene, default to FNA
            setActiveButton(fnaButton);
        }
    }

    private void updateActiveButtonFromPath(String fxmlPath) {
        Button targetButton = null;
        
        if (fxmlPath.contains("fna/FnaMainScene")) {
            targetButton = fnaButton;
        } else if (fxmlPath.contains("crm/CrmScene")) {
            targetButton = crmButton;
        } else if (fxmlPath.contains("insc/InscScene")) {
            targetButton = inscButton;
        } else if (fxmlPath.contains("dashboard/DashboardScene")) {
            targetButton = dashboardButton;
        } else if (fxmlPath.contains("hr/")) {
            targetButton = hrButton;
        } else if (fxmlPath.contains("settings/")) {
            targetButton = settingsButton;
        }
        
        if (targetButton != null) {
            setActiveButton(targetButton);
        }
    }

    // Public method to set active button from external controllers
    public void setActiveButtonByScene(String sceneName) {
        Button targetButton = null;
        
        switch (sceneName.toLowerCase()) {
            case "fna":
            case "finance":
            case "accounting":
                targetButton = fnaButton;
                break;
            case "crm":
                targetButton = crmButton;
                break;
            case "insc":
            case "inventory":
            case "supply":
                targetButton = inscButton;
                break;
            case "dashboard":
                targetButton = dashboardButton;
                break;
            case "hr":
                targetButton = hrButton;
                break;
            case "settings":
                targetButton = settingsButton;
                break;
        }
        
        if (targetButton != null) {
            setActiveButton(targetButton);
        }
    }
}
