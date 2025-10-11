package org.elevate.elevategui.auth;

import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class LoginController {
    @FXML
    private TextField tenantIdField;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private VBox brandBox;

    @FXML
    public void initialize() {
        // Fade in the right brand area for better first impression
        if (brandBox != null) {
            FadeTransition ft = new FadeTransition(Duration.millis(900), brandBox);
            ft.setFromValue(0.0);
            ft.setToValue(1.0);
            ft.setCycleCount(1);
            ft.play();
        }
    }

    @FXML
    private void onLogin() {
        // Hook for authentication; navigation will be wired per app flow
        String tenantId = tenantIdField.getText();
        String username = usernameField.getText();
        String password = passwordField.getText();
        // TODO: validate inputs and trigger auth service
        System.out.println("Login clicked: tenant=" + tenantId + ", user=" + username);
    }
}


