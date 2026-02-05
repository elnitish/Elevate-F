package org.elevate.elevategui.dashboard;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.elevate.elevategui.ElevateApplication;
import org.elevate.elevategui.common.services.ExpenseService;
import org.elevate.elevategui.common.services.PayrollService;
import org.elevate.elevategui.common.services.LeaveService;

import java.io.IOException;
import java.util.List;

public class DashboardController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label totalExpensesLabel;

    @FXML
    private Label totalPayrollLabel;

    @FXML
    private Label pendingLeavesLabel;

    @FXML
    private Button financeButton;

    @FXML
    private Button hrButton;

    @FXML
    private Button inventoryButton;

    @FXML
    private Button logoutButton;

    private ExpenseService expenseService;
    private PayrollService payrollService;
    private LeaveService leaveService;

    @FXML
    public void initialize() {
        expenseService = new ExpenseService();
        payrollService = new PayrollService();
        leaveService = new LeaveService();

        // Load dashboard stats
        loadDashboardStats();

        // Setup button handlers
        if (financeButton != null) {
            financeButton.setOnAction(e -> navigateToFinance());
        }
        if (hrButton != null) {
            hrButton.setOnAction(e -> navigateToHR());
        }
        if (inventoryButton != null) {
            inventoryButton.setOnAction(e -> navigateToInventory());
        }
        if (logoutButton != null) {
            logoutButton.setOnAction(e -> logout());
        }
    }

    private void loadDashboardStats() {
        // Load stats on background thread
        Task<Void> statsTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                try {
                    // Fetch total expenses
                    org.elevate.elevategui.common.backend.ApiResponse<List<?>> expensesResponse = expenseService.getAllExpenses();
                    int totalExpenses = 0;
                    if (expensesResponse.getCode() == 200 && expensesResponse.getData() != null) {
                        totalExpenses = expensesResponse.getData().size();
                    }

                    // Fetch pending payrolls
                    org.elevate.elevategui.common.backend.ApiResponse<List<?>> payrollsResponse = payrollService.getPayrollsByStatus("PENDING_APPROVAL");
                    int pendingPayrolls = 0;
                    if (payrollsResponse.getCode() == 200 && payrollsResponse.getData() != null) {
                        pendingPayrolls = payrollsResponse.getData().size();
                    }

                    // Fetch pending leaves
                    org.elevate.elevategui.common.backend.ApiResponse<List<?>> leavesResponse = leaveService.getAllLeaves();
                    int pendingLeaves = 0;
                    if (leavesResponse.getCode() == 200 && leavesResponse.getData() != null) {
                        for (Object leave : leavesResponse.getData()) {
                            if (leave instanceof java.util.Map) {
                                String status = (String) ((java.util.Map<?, ?>) leave).get("status");
                                if ("PENDING".equals(status)) {
                                    pendingLeaves++;
                                }
                            }
                        }
                    }

                    // Update UI on main thread
                    final int totalExp = totalExpenses;
                    final int totalPay = pendingPayrolls;
                    final int pendLeavs = pendingLeaves;
                    Platform.runLater(() -> {
                        if (totalExpensesLabel != null) {
                            totalExpensesLabel.setText(String.valueOf(totalExp));
                        }
                        if (totalPayrollLabel != null) {
                            totalPayrollLabel.setText(String.valueOf(totalPay));
                        }
                        if (pendingLeavesLabel != null) {
                            pendingLeavesLabel.setText(String.valueOf(pendLeavs));
                        }
                    });
                } catch (Exception e) {
                    // Silently fail and use default values
                    Platform.runLater(() -> {
                        if (totalExpensesLabel != null) totalExpensesLabel.setText("0");
                        if (totalPayrollLabel != null) totalPayrollLabel.setText("0");
                        if (pendingLeavesLabel != null) pendingLeavesLabel.setText("0");
                    });
                }
                return null;
            }
        };

        Thread statsThread = new Thread(statsTask);
        statsThread.setDaemon(true);
        statsThread.start();
    }

    private void navigateToFinance() {
        navigateToScene("fxml/fna/FnaMainScene.fxml", "Finance");
    }

    private void navigateToHR() {
        // Create HR module placeholder (will be built later)
        showPlaceholder("HR Module");
    }

    private void navigateToInventory() {
        navigateToScene("fxml/insc/InscScene.fxml", "Inventory");
    }

    private void navigateToScene(String fxmlPath, String moduleName) {
        try {
            FXMLLoader loader = new FXMLLoader(ElevateApplication.class.getResource(fxmlPath));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) financeButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (IOException e) {
            showPlaceholder(moduleName + " - Error loading: " + e.getMessage());
        }
    }

    private void showPlaceholder(String message) {
        try {
            VBox placeholder = new VBox(20);
            placeholder.setStyle("-fx-alignment: center;");
            Label label = new Label(message);
            label.setStyle("-fx-font-size: 20;");
            Button backButton = new Button("Back to Dashboard");
            backButton.setOnAction(e -> navigateToDashboard());
            placeholder.getChildren().addAll(label, backButton);
            
            Scene scene = new Scene(placeholder);
            Stage stage = (Stage) financeButton.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void navigateToDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(ElevateApplication.class.getResource("fxml/dashboard/DashboardScene.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) financeButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void logout() {
        // Clear session and return to login
        org.elevate.elevategui.common.backend.SessionManager.clearSessionKey();
        try {
            FXMLLoader loader = new FXMLLoader(ElevateApplication.class.getResource("fxml/auth/LoginScene.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


