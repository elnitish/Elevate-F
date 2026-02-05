package org.elevate.elevategui.insc;

import java.math.BigDecimal;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;
import org.elevate.elevategui.insc.dtos.ProductReqDTO;
import org.elevate.elevategui.insc.dtos.ProductResDTO;

public class CreateProductController implements Initializable {
    HttpClientController httpClientController = new HttpClientController();

    @FXML
    private TextField productNameField;
    @FXML
    private TextField categoryIdField;
    @FXML
    private TextArea descriptionField;
    @FXML
    private TextField costPriceField;
    @FXML
    private TextField sellingPriceField;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupFormValidation();
    }

    private void setupFormValidation() {
        // Add input validation for price fields
        costPriceField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue.matches("\\$?\\d*\\.?\\d*")) {
                costPriceField.setText(oldValue);
            }
        });

        sellingPriceField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue.matches("\\$?\\d*\\.?\\d*")) {
                sellingPriceField.setText(oldValue);
            }
        });
    }

    @FXML
    private void onSubmit() {
        if (validateForm()) {
            // Create product object with form data
            ProductReqDTO product = new ProductReqDTO(
                    categoryIdField.getText().trim(),
                    productNameField.getText().trim(),
                    descriptionField.getText().trim(),
                    new BigDecimal(costPriceField.getText().trim()),
                    new BigDecimal(sellingPriceField.getText().trim())
            );

            ApiRequest<ProductReqDTO> request = new ApiRequest<>(
                    "/insc/createProduct",
                    product
            );

            ApiResponse<ProductResDTO> response = httpClientController.POST(request, ProductResDTO.class);
            showSuccessMessage(product);
            clearForm();
        }
    }

    private boolean validateForm() {
        StringBuilder errors = new StringBuilder();

        if (productNameField.getText().trim().isEmpty()) {
            errors.append("• Product Name is required\n");
        }

        if (categoryIdField.getText().trim().isEmpty()) {
            errors.append("• Category ID is required\n");
        }

        if (descriptionField.getText().trim().isEmpty()) {
            errors.append("• Description is required\n");
        }

        if (costPriceField.getText().trim().isEmpty()) {
            errors.append("• Cost Price is required\n");
        }

        if (sellingPriceField.getText().trim().isEmpty()) {
            errors.append("• Selling Price is required\n");
        }

        // Validate price format
        if (!costPriceField.getText().trim().matches("\\$?\\d+\\.?\\d*")) {
            errors.append("• Cost Price must be a valid number\n");
        }

        if (!sellingPriceField.getText().trim().matches("\\$?\\d+\\.?\\d*")) {
            errors.append("• Selling Price must be a valid number\n");
        }

        if (errors.length() > 0) {
            showErrorDialog("Validation Error", "Please fix the following errors:\n\n" + errors.toString());
            return false;
        }

        return true;
    }

    private void showSuccessMessage(ProductReqDTO product) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Product Created Successfully");
        alert.setContentText("Product '" + product.getName() + "' has been created successfully!");
        alert.showAndWait();
    }

    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearForm() {
        productNameField.clear();
        categoryIdField.clear();
        descriptionField.clear();
        costPriceField.clear();
        sellingPriceField.clear();
    }

    // Product data class
    public static class ProductData {
        private String productName;
        private String categoryId;
        private String description;
        private String costPrice;
        private String sellingPrice;

        public ProductData(String productName, String categoryId, String description,
                           String costPrice, String sellingPrice) {
            this.productName = productName;
            this.categoryId = categoryId;
            this.description = description;
            this.costPrice = costPrice;
            this.sellingPrice = sellingPrice;
        }

        // Getters
        public String getProductName() {
            return productName;
        }

        public String getCategoryId() {
            return categoryId;
        }

        public String getDescription() {
            return description;
        }

        public String getCostPrice() {
            return costPrice;
        }

        public String getSellingPrice() {
            return sellingPrice;
        }

        // Setters
        public void setProductName(String productName) {
            this.productName = productName;
        }

        public void setCategoryId(String categoryId) {
            this.categoryId = categoryId;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public void setCostPrice(String costPrice) {
            this.costPrice = costPrice;
        }

        public void setSellingPrice(String sellingPrice) {
            this.sellingPrice = sellingPrice;
        }
    }
}
