package org.elevate.elevategui.common.fxmlcontrollers;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TopNavbarController {

    private final StringProperty tenantName = new SimpleStringProperty(this, "tenantName", "Tenant");

    @FXML
    private Label tenantLabel;

    @FXML
    private TextField searchField;

    @FXML
    private Button userButton;

    @FXML
    private Button logoutButton;

    @FXML
    private void initialize() {
        tenantLabel.textProperty().bind(tenantName);
    }

    public StringProperty tenantNameProperty() {
        return tenantName;
    }

    public void setTenantName(String name) {
        tenantName.set(name);
    }

    public String getTenantName() {
        return tenantName.get();
    }

    @FXML
    private void onSearch() {
        String query = searchField.getText();
        // Implement search integration point; no-op for now
    }

    @FXML
    private void onUser() {
        // Hook for opening user profile/account menu
    }

    @FXML
    private void onLogout() {
        // Hook for logout action
    }
}
