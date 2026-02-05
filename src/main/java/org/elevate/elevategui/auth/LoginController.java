package org.elevate.elevategui.auth;

import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.elevate.elevategui.ElevateApplication;
import org.elevate.elevategui.common.backend.SessionManager;
import org.elevate.elevategui.common.services.AuthService;

import java.io.IOException;
import java.util.Map;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField tenantIdField;

    @FXML
    private Button loginButton;

    @FXML
    private VBox brandBox;

    @FXML
    private Label errorLabel;

    @FXML
    private ProgressIndicator loadingSpinner;

    private AuthService authService;

    @FXML
    public void initialize() {
        authService = new AuthService();
        
        // Hide error label and loading spinner initially
        if (errorLabel != null) {
            errorLabel.setVisible(false);
        }
        if (loadingSpinner != null) {
            loadingSpinner.setVisible(false);
        }

        // Fade in the brand area
        if (brandBox != null) {
            FadeTransition ft = new FadeTransition(Duration.millis(900), brandBox);
            ft.setFromValue(0.0);
            ft.setToValue(1.0);
            ft.setCycleCount(1);
            ft.play();
        }

        // Allow Enter key to trigger login
        if (passwordField != null) {
            passwordField.setOnAction(e -> onLogin());
        }
    }

    @FXML
    private void onLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String tenantId = tenantIdField != null ? tenantIdField.getText().trim() : "";

        // Validation
        if (username.isEmpty() || password.isEmpty() || tenantId.isEmpty()) {
            showError("Username, password, and tenant ID cannot be empty");
            return;
        }

        // Show loading state
        setLoadingState(true);
        clearError();

        // Run login on background thread to prevent UI freeze
        Task<Void> loginTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                try {
                    org.elevate.elevategui.common.backend.ApiResponse<?> response = authService.login(username, password, tenantId);

                    if (response.getCode() == 200) {
                        // Login successful, navigate to dashboard
                        Platform.runLater(() -> {
                            navigateToDashboard();
                        });
                    } else {
                        // Login failed
                        String errorMessage = response.getMessage() != null ? response.getMessage() : "Login failed. Please try again.";
                        Platform.runLater(() -> {
                            showError(errorMessage);
                            setLoadingState(false);
                        });
                    }
                } catch (Exception e) {
                    String errorMsg = "Error: " + (e.getMessage() != null ? e.getMessage() : "Network error");
                    Platform.runLater(() -> {
                        showError(errorMsg);
                        setLoadingState(false);
                    });
                }
                return null;
            }
        };

        Thread loginThread = new Thread(loginTask);
        loginThread.setDaemon(true);
        loginThread.start();
    }

    private void setLoadingState(boolean loading) {
        if (loadingSpinner != null) {
            loadingSpinner.setVisible(loading);
        }
        if (loginButton != null) {
            loginButton.setDisable(loading);
        }
    }

    private void showError(String message) {
        if (errorLabel != null) {
            errorLabel.setText(message);
            errorLabel.setVisible(true);
        }
    }

    private void clearError() {
        if (errorLabel != null) {
            errorLabel.setVisible(false);
        }
    }

    private void navigateToDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(ElevateApplication.class.getResource("fxml/dashboard/DashboardScene.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (IOException e) {
            showError("Error loading dashboard: " + e.getMessage());
            setLoadingState(false);
        }
    }
}


