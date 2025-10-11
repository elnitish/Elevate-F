package org.elevate.elevategui.fna;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class FnaMainController {

    // Header actions and search
    @FXML private Button createInvoiceButton;
    @FXML private TextField invoiceSearchField;
    @FXML private Button createPaymentButton;
    @FXML private TextField paymentSearchField;

    // Invoices table and columns
    @FXML private TableView<?> invoicesTable;
    @FXML private TableColumn<?, ?> invoiceIdCol;
    @FXML private TableColumn<?, ?> invoiceNameCol;
    @FXML private TableColumn<?, ?> invoiceStatusCol;
    @FXML private TableColumn<?, ?> invoiceTotalCol;
    @FXML private TableColumn<?, ?> invoiceRemainingCol;
    @FXML private TableColumn<?, ?> invoiceDateCol;

    // Payments table and columns
    @FXML private TableView<?> paymentsTable;
    @FXML private TableColumn<?, ?> paymentIdCol;
    @FXML private TableColumn<?, ?> paymentInvoiceIdCol;
    @FXML private TableColumn<?, ?> paymentAmountCol;
    @FXML private TableColumn<?, ?> paymentDateCol;
    @FXML private TableColumn<?, ?> paymentMethodCol;

    @FXML
    public void initialize() {
        // Controller is wired; user will provide dynamic data/population.
    }
}


