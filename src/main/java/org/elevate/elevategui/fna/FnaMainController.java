package org.elevate.elevategui.fna;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;
import org.elevate.elevategui.fna.dtos.InvoiceResDTO;
import org.elevate.elevategui.fna.dtos.PaymentResDTO;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class FnaMainController {

    private final HttpClientController httpClient = new HttpClientController();
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // Header actions and search
    @FXML private Button createInvoiceButton;
    @FXML private TextField invoiceSearchField;
    @FXML private Button createPaymentButton;
    @FXML private TextField paymentSearchField;

    // Invoices table and columns
    @FXML private TableView<InvoiceResDTO> invoicesTable;
    @FXML private TableColumn<InvoiceResDTO, Long> invoiceIdCol;
    @FXML private TableColumn<InvoiceResDTO, String> invoiceNameCol;
    @FXML private TableColumn<InvoiceResDTO, String> invoiceStatusCol;
    @FXML private TableColumn<InvoiceResDTO, BigDecimal> invoiceTotalCol;
    @FXML private TableColumn<InvoiceResDTO, BigDecimal> invoiceRemainingCol;
    @FXML private TableColumn<InvoiceResDTO, String> invoiceDateCol;

    // Payments table and columns
    @FXML private TableView<PaymentResDTO> paymentsTable;
    @FXML private TableColumn<PaymentResDTO, String> paymentIdCol;
    @FXML private TableColumn<PaymentResDTO, Long> paymentInvoiceIdCol;
    @FXML private TableColumn<PaymentResDTO, BigDecimal> paymentAmountCol;
    @FXML private TableColumn<PaymentResDTO, String> paymentDateCol;
    @FXML private TableColumn<PaymentResDTO, String> paymentMethodCol;

    private final ObservableList<InvoiceResDTO> invoiceData = FXCollections.observableArrayList();
    private final ObservableList<PaymentResDTO> paymentData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupTableColumns();
        setupSearchFunctionality();
        loadInvoices();
        loadPayments();
    }

    private void setupTableColumns() {
        // Invoice table columns
        invoiceIdCol.setCellValueFactory(new PropertyValueFactory<>("invoiceId"));
        invoiceNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        invoiceStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        invoiceTotalCol.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
        invoiceRemainingCol.setCellValueFactory(new PropertyValueFactory<>("remainingAmount"));
        invoiceDateCol.setCellValueFactory(cellData -> {
            if (cellData.getValue().getDate() != null) {
                return new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getDate().format(dateFormatter)
                );
            }
            return new javafx.beans.property.SimpleStringProperty("");
        });

        // Payment table columns
        paymentIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        paymentInvoiceIdCol.setCellValueFactory(new PropertyValueFactory<>("invoiceId"));
        paymentAmountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        paymentDateCol.setCellValueFactory(cellData -> {
            if (cellData.getValue().getPaymentDate() != null) {
                return new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getPaymentDate().format(dateTimeFormatter)
                );
            }
            return new javafx.beans.property.SimpleStringProperty("");
        });
        paymentMethodCol.setCellValueFactory(new PropertyValueFactory<>("method"));

        // Set table data
        invoicesTable.setItems(invoiceData);
        paymentsTable.setItems(paymentData);
    }

    private void setupSearchFunctionality() {
        // Invoice search
        invoiceSearchField.textProperty().addListener((__, ___, newValue) -> {
            filterInvoices(newValue);
        });

        // Payment search
        paymentSearchField.textProperty().addListener((__, ___, newValue) -> {
            filterPayments(newValue);
        });
    }

    private void loadInvoices() {
        CompletableFuture.supplyAsync(() -> {
            try {
                ApiRequest<?> request = new ApiRequest<>(null, "/finance/getAllInvoices");
                ApiResponse<List<InvoiceResDTO>> response = httpClient.GETList(request, InvoiceResDTO.class);
                
                if (response.getCode() == 200) {
                    return response.getData();
                }
                return null;
            } catch (Exception e) {
                System.err.println("Error loading invoices: " + e.getMessage());
                return null;
            }
        }).thenAccept(invoices -> {
            Platform.runLater(() -> {
                if (invoices != null) {
                    invoiceData.clear();
                    invoiceData.addAll(invoices);
                }
            });
        });
    }

    private void loadPayments() {
        CompletableFuture.supplyAsync(() -> {
            try {
                ApiRequest<?> request = new ApiRequest<>(null, "/payments/getAllPayments");
                ApiResponse<List<PaymentResDTO>> response = httpClient.GETList(request, PaymentResDTO.class);
                
                if (response.getCode() == 200) {
                    return response.getData();
                }
                return null;
            } catch (Exception e) {
                System.err.println("Error loading payments: " + e.getMessage());
                return null;
            }
        }).thenAccept(payments -> {
            Platform.runLater(() -> {
                if (payments != null) {
                    paymentData.clear();
                    paymentData.addAll(payments);
                }
            });
        });
    }

    private void filterInvoices(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            invoicesTable.setItems(invoiceData);
        } else {
            ObservableList<InvoiceResDTO> filteredData = FXCollections.observableArrayList();
            String lowerSearchText = searchText.toLowerCase();
            
            for (InvoiceResDTO invoice : invoiceData) {
                if (invoice.getInvoiceId().toString().contains(lowerSearchText) ||
                    (invoice.getName() != null && invoice.getName().toLowerCase().contains(lowerSearchText)) ||
                    (invoice.getStatus() != null && invoice.getStatus().toLowerCase().contains(lowerSearchText))) {
                    filteredData.add(invoice);
                }
            }
            invoicesTable.setItems(filteredData);
        }
    }

    private void filterPayments(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            paymentsTable.setItems(paymentData);
        } else {
            ObservableList<PaymentResDTO> filteredData = FXCollections.observableArrayList();
            String lowerSearchText = searchText.toLowerCase();
            
            for (PaymentResDTO payment : paymentData) {
                if ((payment.getId() != null && payment.getId().toLowerCase().contains(lowerSearchText)) ||
                    (payment.getInvoiceId() != null && payment.getInvoiceId().toString().contains(lowerSearchText)) ||
                    (payment.getMethod() != null && payment.getMethod().toLowerCase().contains(lowerSearchText))) {
                    filteredData.add(payment);
                }
            }
            paymentsTable.setItems(filteredData);
        }
    }

    @FXML
    private void handleCreateInvoice() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/elevate/elevategui/fxml/fna/CreateInvoiceScene.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setTitle("Create Invoice");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.err.println("Error opening Create Invoice window: " + e.getMessage());
        }
    }

    @FXML
    private void handleCreatePayment() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/elevate/elevategui/fxml/fna/CreatePaymentScene.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setTitle("Create Payment");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.err.println("Error opening Create Payment window: " + e.getMessage());
        }
    }
}


