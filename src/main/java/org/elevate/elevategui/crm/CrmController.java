package org.elevate.elevategui.crm;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CrmController {

    // Metric
    @FXML private Label totalCustomersValueLabel;

    // Service buttons
    @FXML private Button customerBalanceButton;
    @FXML private Button customerLedgerButton;

    // Customers table
    @FXML private Button addCustomerButton;
    @FXML private TextField customerSearchField;
    @FXML private TableView<?> customersTable;
    @FXML private TableColumn<?, ?> customerIdCol;
    @FXML private TableColumn<?, ?> customerNameCol;
    @FXML private TableColumn<?, ?> customerEmailCol;
    @FXML private TableColumn<?, ?> customerPhoneCol;
    @FXML private TableColumn<?, ?> customerAddressCol;

    @FXML
    public void initialize() {
        // Controller wired; user will provide dynamic data population & event handlers.
    }
}


