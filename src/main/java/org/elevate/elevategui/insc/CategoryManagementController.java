package org.elevate.elevategui.insc;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javafx.application.Platform;
import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import org.elevate.elevategui.insc.dtos.CategoryResDTO;

public class CategoryManagementController {
    
    @FXML
    private TableView<CategoryResDTO> categoryTable;
    
    @FXML
    private TableColumn<CategoryResDTO, Integer> idColumn;
    
    @FXML
    private TableColumn<CategoryResDTO, String> nameColumn;
    
    private ObservableList<CategoryResDTO> categoryList;
    private HttpClientController httpClient = new HttpClientController();
    
    @FXML
    public void initialize() {
        // Initialize table columns
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        // Load initial data
        loadCategories();
    }
    
    @FXML
    private void onSearchCategories() {
        // For now, just reload all categories
        // In a real implementation, you might want to add a search dialog
        loadCategories();
    }
    
    @FXML
    private void onCreateCategory() {
    }
    
    private void loadCategories() {
        try {
            // Create API request to fetch categories
            ApiRequest<Object> request = new ApiRequest<>(null, "/category/getAllCategory");
            
            ApiResponse<List<CategoryResDTO>> response = httpClient.GETList(request, CategoryResDTO.class);
            
            if (response.getCode() == 200) {
                // Parse the response and populate the table
                if (response.getData() != null) {
                    Platform.runLater(()->{
                        categoryList =  FXCollections.observableArrayList(response.getData());
                        categoryTable.setItems(categoryList);
                    });


                } else {
                    // Add sample data for testing if no data returned
                    categoryList.clear();
                }
            } else {                categoryList.clear();

                showAlert("Error", "Failed to load categories: " + response.getMessage());
                // Add sample data for testing
            }
        } catch (Exception e) {
            showAlert("Error", "An error occurred while loading categories: " + e.getMessage());
        }
    }

    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
