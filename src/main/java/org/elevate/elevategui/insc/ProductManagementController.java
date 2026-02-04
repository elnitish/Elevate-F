package org.elevate.elevategui.insc;

import java.math.BigDecimal;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ResourceBundle;

import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;
import org.elevate.elevategui.insc.dtos.ProductResDTO;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProductManagementController implements Initializable {

    HttpClientController httpClientController = new HttpClientController();
    
    @FXML private TableView<ProductResDTO> productTable;
    @FXML private TableColumn<ProductResDTO, String> productIdColumn;
    @FXML private TableColumn<ProductResDTO, String> nameColumn;
    @FXML private TableColumn<ProductResDTO, String> categoryColumn;
    @FXML private TableColumn<ProductResDTO, BigDecimal> costPriceColumn;
    @FXML private TableColumn<ProductResDTO, BigDecimal> sellingPriceColumn;
    @FXML private TableColumn<ProductResDTO, LocalDateTime> createdAtColumn;
    @FXML private TableColumn<ProductResDTO, String> descriptionColumn;
    
    private ObservableList<ProductResDTO> productData;
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupTableColumns();
        loadTableData();
    }
    
    private void setupTableColumns() {
        productIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("categoryId"));
        costPriceColumn.setCellValueFactory(new PropertyValueFactory<>("costPrice"));
        sellingPriceColumn.setCellValueFactory(new PropertyValueFactory<>("sellingPrice"));
        createdAtColumn.setCellValueFactory(new PropertyValueFactory<>("createdAt"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
    }

    private void loadTableData() {
        ApiRequest<?> request = new ApiRequest<>(
                null,
                "/insc/getAllProducts"
        );
        ApiResponse<List<ProductResDTO>> response = httpClientController.GETList(request, ProductResDTO.class);
        System.out.println(response.getData());
        productData = FXCollections.observableArrayList(response.getData());
        productTable.setItems(productData);
    }

    @FXML
    private void onSearchProducts() {
        // TODO: Implement search functionality
        System.out.println("Search Products clicked");
    }
    
    @FXML
    private void onCreateProduct() {
        // TODO: Implement create product functionality
        System.out.println("Create Product clicked");
    }

}
