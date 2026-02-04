package org.elevate.elevategui.fna;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;
import org.elevate.elevategui.fna.dtos.PaymentReqDTO;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

public class CreatePaymentController {

    private final HttpClientController httpClient = new HttpClientController();

    // Form fields
    @FXML private TextField invoiceIdField;
    @FXML private TextField customerIdField;
    @FXML private TextField amountField;
    @FXML private ComboBox<String> methodComboBox;
    @FXML private TextField transactionRefField;

    // Buttons
    @FXML private Button cancelButton;
    @FXML private Button createPaymentButton;

    @FXML
    public void initialize() {
        setupMethodComboBox();
        setupButtonActions();
    }

    private void setupMethodComboBox() {
        methodComboBox.setItems(FXCollections.observableArrayList("CASH", "CARD", "BANK_TRANSFER", "CHECK", "OTHER"));
        methodComboBox.setValue("CASH");
    }

    private void setupButtonActions() {
        cancelButton.setOnAction(__ -> closeWindow());
        createPaymentButton.setOnAction(__ -> createPayment());
    }

    private void createPayment() {
        if (!validateForm()) {
            return;
        }

        try {
            // Create payment request
            PaymentReqDTO paymentRequest = new PaymentReqDTO();
            paymentRequest.setInvoiceId(Long.parseLong(invoiceIdField.getText().trim()));
            paymentRequest.setCustomerId(Long.parseLong(customerIdField.getText().trim()));
            paymentRequest.setAmount(new BigDecimal(amountField.getText().trim()));
            paymentRequest.setMethod(methodComboBox.getValue());
            paymentRequest.setTransactionRef(transactionRefField.getText().trim());

            // Send API request
            CompletableFuture.supplyAsync(() -> {
                try {
                    ApiRequest<PaymentReqDTO> request = new ApiRequest<>(paymentRequest, "/payments/createPayment");
                    ApiResponse<Object> response = httpClient.POST(request, Object.class);
                    return response;
                } catch (Exception e) {
                    System.err.println("Error creating payment: " + e.getMessage());
                    return null;
                }
            }).thenAccept(response -> {
                Platform.runLater(() -> {
                    if (response != null && response.getCode() == 200) {
                        showAlert("Success", "Payment created successfully!");
                        closeWindow();
                    } else {
                        showAlert("Error", "Failed to create payment. Please try again.");
                    }
                });
            });

        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter valid numbers for Invoice ID, Customer ID, and Amount.");
        }
    }

    private boolean validateForm() {
        if (invoiceIdField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Invoice ID is required.");
            return false;
        }
        if (customerIdField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Customer ID is required.");
            return false;
        }
        if (amountField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Amount is required.");
            return false;
        }
        if (methodComboBox.getValue() == null) {
            showAlert("Validation Error", "Payment Method is required.");
            return false;
        }

        try {
            Long.parseLong(invoiceIdField.getText().trim());
            Long.parseLong(customerIdField.getText().trim());
            BigDecimal amount = new BigDecimal(amountField.getText().trim());
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                showAlert("Validation Error", "Amount must be greater than 0.");
                return false;
            }
        } catch (NumberFormatException e) {
            showAlert("Validation Error", "Please enter valid numbers for Invoice ID, Customer ID, and Amount.");
            return false;
        }

        return true;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void closeWindow() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }
}
