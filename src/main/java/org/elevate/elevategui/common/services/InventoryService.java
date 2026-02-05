package org.elevate.elevategui.common.services;

import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * InventoryService handles all inventory and supply chain API calls.
 * Products, stock levels, categories, and purchase orders.
 */
public class InventoryService {

    private final HttpClientController httpClient;

    public InventoryService() {
        this.httpClient = new HttpClientController();
    }

    // ============ PRODUCTS ============

    /**
     * Get all products.
     */
    public ApiResponse getAllProducts() {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/products", null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Create a new product.
     */
    public ApiResponse createProduct(String productName, int categoryId, double price, String description) {
        Map<String, Object> data = new HashMap<>();
        data.put("productName", productName);
        data.put("categoryId", categoryId);
        data.put("price", price);
        data.put("description", description);

        ApiRequest<Object> request = new ApiRequest<>("/inventory/products", data);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Get product by ID.
     */
    public ApiResponse getProductById(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/products/" + id, null);
        return httpClient.GET(request, Map.class);
    }

    /**
     * Update product.
     */
    public ApiResponse updateProduct(int id, String productName, int categoryId, double price, String description) {
        Map<String, Object> data = new HashMap<>();
        data.put("productName", productName);
        data.put("categoryId", categoryId);
        data.put("price", price);
        data.put("description", description);

        ApiRequest<Object> request = new ApiRequest<>("/inventory/products/" + id, data);
        return httpClient.PUT(request, Map.class);
    }

    /**
     * Delete product.
     */
    public ApiResponse deleteProduct(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/products/" + id, null);
        return httpClient.DELETE(request, Map.class);
    }

    // ============ CATEGORIES ============

    /**
     * Get all categories.
     */
    public ApiResponse getAllCategories() {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/categories", null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Create a new category.
     */
    public ApiResponse createCategory(String categoryName, String description) {
        Map<String, Object> data = new HashMap<>();
        data.put("categoryName", categoryName);
        data.put("description", description);

        ApiRequest<Object> request = new ApiRequest<>("/inventory/categories", data);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Update category.
     */
    public ApiResponse updateCategory(int id, String categoryName, String description) {
        Map<String, Object> data = new HashMap<>();
        data.put("categoryName", categoryName);
        data.put("description", description);

        ApiRequest<Object> request = new ApiRequest<>("/inventory/categories/" + id, data);
        return httpClient.PUT(request, Map.class);
    }

    /**
     * Delete category.
     */
    public ApiResponse deleteCategory(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/categories/" + id, null);
        return httpClient.DELETE(request, Map.class);
    }

    // ============ STOCK LEVELS ============

    /**
     * Get all stock levels.
     */
    public ApiResponse getAllStockLevels() {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/stock-levels", null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get stock level for a product.
     */
    public ApiResponse getStockLevelByProduct(int productId) {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/stock-levels/product/" + productId, null);
        return httpClient.GET(request, Map.class);
    }

    // ============ PURCHASE ORDERS ============

    /**
     * Get all purchase orders.
     */
    public ApiResponse getAllPurchaseOrders() {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/orders", null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Create a new purchase order.
     */
    public ApiResponse createPurchaseOrder(int supplierId, String orderDate, List<?> items) {
        Map<String, Object> data = new HashMap<>();
        data.put("supplierId", supplierId);
        data.put("orderDate", orderDate);
        data.put("items", items);

        ApiRequest<Object> request = new ApiRequest<>("/inventory/orders", data);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Get purchase order by ID.
     */
    public ApiResponse getPurchaseOrderById(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/orders/" + id, null);
        return httpClient.GET(request, Map.class);
    }

    /**
     * Update purchase order.
     */
    public ApiResponse updatePurchaseOrder(int id, int supplierId, String orderDate, List<?> items) {
        Map<String, Object> data = new HashMap<>();
        data.put("supplierId", supplierId);
        data.put("orderDate", orderDate);
        data.put("items", items);

        ApiRequest<Object> request = new ApiRequest<>("/inventory/orders/" + id, data);
        return httpClient.PUT(request, Map.class);
    }

    /**
     * Delete purchase order.
     */
    public ApiResponse deletePurchaseOrder(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/inventory/orders/" + id, null);
        return httpClient.DELETE(request, Map.class);
    }
}
