package org.elevate.elevategui.insc;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;
import org.elevate.elevategui.insc.dtos.PurchaseOrderResDTO;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;

public class InscController {

    HttpClientController httpClientController = new HttpClientController();

    // Metrics values
    @FXML
    private Label totalProductsValueLabel;
    @FXML
    private Label totalSuppliersValueLabel;
    @FXML
    private Label totalCategoriesValueLabel;

    // Service buttons
    @FXML
    private Button productMgmtButton;
    @FXML
    private Button categoryMgmtButton;
    @FXML
    private Button supplierMgmtButton;

    // Purchase orders
    @FXML
    private Button createPurchaseOrderButton;
    @FXML
    private TableView<PurchaseOrderResDTO> purchaseOrdersTable;
    @FXML
    private TableColumn<PurchaseOrderResDTO, String> poIdCol;
    @FXML
    private TableColumn<PurchaseOrderResDTO, String> poSupplierIdCol;
    @FXML
    private TableColumn<PurchaseOrderResDTO, LocalDate> poDateCol;
    @FXML
    private TableColumn<PurchaseOrderResDTO, String> poStatusCol;

    @FXML
    public void initialize() {
        // Initialize table column cell value factories
        poIdCol.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));

        poSupplierIdCol.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getSupplierId()));

        poDateCol.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getOrderDate()));

        poStatusCol.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getStatus()));

        initializePurchaseOrderTable();
    }

    private void initializePurchaseOrderTable() {
        try {
            // Create API request for fetching purchase orders
            ApiRequest<Void> request = new ApiRequest<>(null, "/purchaseOrder/getAllPurchaseOrder");

            // Make GET request to fetch purchase orders list
            ApiResponse<Object> response = httpClientController.GET(request, Object.class);
            System.out.println(response.toString());

            // Check if response is successful
            if (response != null && response.getCode() == 200 && response.getData() != null) {
                Object data = response.getData();
                List<PurchaseOrderResDTO> purchaseOrders = null;

                // Handle JSON deserialization for list of PurchaseOrderResDTO
                ObjectMapper mapper = new ObjectMapper();

                // Convert the list to JSON string and then deserialize to List<PurchaseOrderResDTO>
                String jsonString = mapper.writeValueAsString(data);
                System.out.println(jsonString);
                purchaseOrders = mapper.readValue(jsonString, new TypeReference<List<PurchaseOrderResDTO>>() {
                });
                System.out.println(purchaseOrders);
                if (purchaseOrders != null && !purchaseOrders.isEmpty()) {
                    // Clear existing items and add new ones to the table
                    List<PurchaseOrderResDTO> finalPurchaseOrders = purchaseOrders;
                    Platform.runLater(() -> {
                    purchaseOrdersTable.getItems().clear();
                    purchaseOrdersTable.getItems().addAll(finalPurchaseOrders);
                    });

                    System.out.println("Successfully loaded " + purchaseOrders.size() + " purchase orders");
                } else {
                    System.out.println("No purchase orders found");
                }
            } else {
                System.err.println("Failed to fetch purchase orders. Response code: " +
                        (response != null ? response.getCode() : "null"));
            }
        } catch (Exception e) {
            System.err.println("Error loading purchase orders: " + e.getMessage());
            e.printStackTrace();

             Platform.runLater(() -> {
                 Alert alert = new Alert(Alert.AlertType.ERROR);
                 alert.setTitle("Error");
                 alert.setHeaderText("Failed to load purchase orders");
                 alert.setContentText("Please check your connection and try again.");
                 alert.showAndWait();
             });
        }
    }

    @FXML
    private void renderProductManagementScene(){
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Product Management");
            alert.setHeaderText("Product Management");
            alert.setContentText("Product Management");
            alert.showAndWait();
        });
    }
}


