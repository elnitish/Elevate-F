package org.elevate.elevategui.fna;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;
import org.elevate.elevategui.fna.dtos.InvoiceItemReqDTO;
import org.elevate.elevategui.fna.dtos.InvoiceReqDTO;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class CreateInvoiceController {

    private final HttpClientController httpClient = new HttpClientController();
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Form fields
    @FXML private TextField customerNameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private TextField customerIdField;
    @FXML private DatePicker invoiceDatePicker;
    @FXML private ComboBox<String> statusComboBox;

    // Items table
    @FXML private TableView<InvoiceItemReqDTO> itemsTable;
    @FXML private TableColumn<InvoiceItemReqDTO, String> productIdCol;
    @FXML private TableColumn<InvoiceItemReqDTO, Integer> quantityCol;
    @FXML private TableColumn<InvoiceItemReqDTO, BigDecimal> unitPriceCol;
    @FXML private TableColumn<InvoiceItemReqDTO, BigDecimal> totalPriceCol;
    @FXML private TableColumn<InvoiceItemReqDTO, String> actionsCol;

    // Buttons
    @FXML private Button addItemButton;
    @FXML private Button cancelButton;
    @FXML private Button createInvoiceButton;

    private final ObservableList<InvoiceItemReqDTO> itemsData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupStatusComboBox();
        setupItemsTable();
        setupButtonActions();
    }

    private void setupStatusComboBox() {
        statusComboBox.setItems(FXCollections.observableArrayList("PENDING", "PAID", "CANCELLED"));
        statusComboBox.setValue("PENDING");
    }

    private void setupItemsTable() {
        // Configure table columns
        productIdCol.setCellValueFactory(new PropertyValueFactory<>("productId"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        unitPriceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        totalPriceCol.setCellValueFactory(cellData -> {
            InvoiceItemReqDTO item = cellData.getValue();
            if (item.getQuantity() != null && item.getUnitPrice() != null) {
                BigDecimal total = item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
                return new javafx.beans.property.SimpleObjectProperty<>(total);
            }
            return new javafx.beans.property.SimpleObjectProperty<>(BigDecimal.ZERO);
        });

        // Actions column with delete button
        actionsCol.setCellFactory(__ -> new TableCell<InvoiceItemReqDTO, String>() {
            private final Button deleteButton = new Button("Delete");

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    deleteButton.setOnAction(__ -> {
                        InvoiceItemReqDTO invoiceItem = getTableView().getItems().get(getIndex());
                        itemsData.remove(invoiceItem);
                    });
                    setGraphic(deleteButton);
                }
            }
        });

        itemsTable.setItems(itemsData);
    }

    private void setupButtonActions() {
        addItemButton.setOnAction(__ -> addNewItem());
        cancelButton.setOnAction(__ -> closeWindow());
        createInvoiceButton.setOnAction(__ -> createInvoice());
    }

    private void addNewItem() {
        // Create a dialog to add new item
        Dialog<InvoiceItemReqDTO> dialog = new Dialog<>();
        dialog.setTitle("Add Invoice Item");
        dialog.setHeaderText("Enter item details");

        // Create form fields
        TextField productIdField = new TextField();
        productIdField.setPromptText("Product ID (UUID)");
        
        TextField quantityField = new TextField();
        quantityField.setPromptText("Quantity");
        
        TextField unitPriceField = new TextField();
        unitPriceField.setPromptText("Unit Price");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Product ID:"), 0, 0);
        grid.add(productIdField, 1, 0);
        grid.add(new Label("Quantity:"), 0, 1);
        grid.add(quantityField, 1, 1);
        grid.add(new Label("Unit Price:"), 0, 2);
        grid.add(unitPriceField, 1, 2);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                try {
                    String productId = productIdField.getText().trim();
                    Integer quantity = Integer.parseInt(quantityField.getText().trim());
                    BigDecimal unitPrice = new BigDecimal(unitPriceField.getText().trim());
                    
                    if (productId.isEmpty() || quantity <= 0 || unitPrice.compareTo(BigDecimal.ZERO) <= 0) {
                        showAlert("Invalid Input", "Please enter valid values for all fields.");
                        return null;
                    }
                    
                    return new InvoiceItemReqDTO(null, productId, quantity, unitPrice);
                } catch (NumberFormatException ex) {
                    showAlert("Invalid Input", "Please enter valid numbers for quantity and unit price.");
                    return null;
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(item -> {
            if (item != null) {
                itemsData.add(item);
            }
        });
    }

    private void createInvoice() {
        if (!validateForm()) {
            return;
        }

        try {
            // Create invoice request
            InvoiceReqDTO invoiceRequest = new InvoiceReqDTO();
            invoiceRequest.setName(customerNameField.getText().trim());
            invoiceRequest.setEmail(emailField.getText().trim());
            invoiceRequest.setPhone(phoneField.getText().trim());
            invoiceRequest.setCustomerId(Long.parseLong(customerIdField.getText().trim()));
            invoiceRequest.setDate(invoiceDatePicker.getValue().format(dateFormatter));
            invoiceRequest.setStatus(statusComboBox.getValue());
            invoiceRequest.setItems(new ArrayList<>(itemsData));

            // Send API request
            CompletableFuture.supplyAsync(() -> {
                try {
                    ApiRequest<InvoiceReqDTO> request = new ApiRequest<>(invoiceRequest, "/finance/createInvoice");
                    ApiResponse<Object> response = httpClient.POST(request, Object.class);
                    return response;
                } catch (Exception e) {
                    System.err.println("Error creating invoice: " + e.getMessage());
                    return null;
                }
            }).thenAccept(response -> {
                Platform.runLater(() -> {
                    if (response != null && response.getCode() == 200) {
                        showAlert("Success", "Invoice created successfully!");
                        closeWindow();
                    } else {
                        showAlert("Error", "Failed to create invoice. Please try again.");
                    }
                });
            });

        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter a valid Customer ID.");
        }
    }

    private boolean validateForm() {
        if (customerNameField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Customer Name is required.");
            return false;
        }
        if (phoneField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Phone is required.");
            return false;
        }
        if (customerIdField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Customer ID is required.");
            return false;
        }
        if (invoiceDatePicker.getValue() == null) {
            showAlert("Validation Error", "Invoice Date is required.");
            return false;
        }
        if (statusComboBox.getValue() == null) {
            showAlert("Validation Error", "Status is required.");
            return false;
        }
        if (itemsData.isEmpty()) {
            showAlert("Validation Error", "At least one invoice item is required.");
            return false;
        }

        try {
            Long.parseLong(customerIdField.getText().trim());
        } catch (NumberFormatException e) {
            showAlert("Validation Error", "Customer ID must be a valid number.");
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
