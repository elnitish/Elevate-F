package org.elevate.elevategui.common.services;

import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ExpenseService handles all expense-related API calls.
 * CRUD operations, filtering by status/category/date, and approval workflows.
 */
public class ExpenseService {

    private final HttpClientController httpClient;

    public ExpenseService() {
        this.httpClient = new HttpClientController();
    }

    /**
     * Create a new expense.
     */
    public ApiResponse createExpense(double amount, String category, String description,
                                        String expenseDate, String referenceNumber, String status) {
        Map<String, Object> data = new HashMap<>();
        data.put("amount", amount);
        data.put("category", category);
        data.put("description", description);
        data.put("expenseDate", expenseDate);
        data.put("referenceNumber", referenceNumber);
        data.put("status", status);

        ApiRequest<Object> request = new ApiRequest<>("/finance/expenses", data);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Get all expenses.
     */
    public ApiResponse getAllExpenses() {
        ApiRequest<Object> request = new ApiRequest<>("/finance/expenses", null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get expense by ID.
     */
    public ApiResponse getExpenseById(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/expenses/" + id, null);
        return httpClient.GET(request, Map.class);
    }

    /**
     * Get expenses by status.
     */
    public ApiResponse getExpensesByStatus(String status) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/expenses/by-status/" + status, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get expenses by category.
     */
    public ApiResponse getExpensesByCategory(String category) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/expenses/by-category/" + category, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get expenses by date range.
     */
    public ApiResponse getExpensesByDateRange(String startDate, String endDate) {
        String path = "/finance/expenses/by-date-range?startDate=" + startDate + "&endDate=" + endDate;
        ApiRequest<Object> request = new ApiRequest<>(path, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Update an expense.
     */
    public ApiResponse updateExpense(int id, double amount, String category, String description,
                                        String expenseDate, String referenceNumber, String status) {
        Map<String, Object> data = new HashMap<>();
        data.put("amount", amount);
        data.put("category", category);
        data.put("description", description);
        data.put("expenseDate", expenseDate);
        data.put("referenceNumber", referenceNumber);
        data.put("status", status);

        ApiRequest<Object> request = new ApiRequest<>("/finance/expenses/" + id, data);
        return httpClient.PUT(request, Map.class);
    }

    /**
     * Delete an expense.
     */
    public ApiResponse deleteExpense(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/expenses/" + id, null);
        return httpClient.DELETE(request, Map.class);
    }

    /**
     * Approve an expense.
     */
    public ApiResponse approveExpense(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/expenses/" + id + "/approve", null);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Reject an expense.
     */
    public ApiResponse rejectExpense(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/expenses/" + id + "/reject", null);
        return httpClient.POST(request, Map.class);
    }
}
