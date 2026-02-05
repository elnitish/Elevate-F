package org.elevate.elevategui.common.services;

import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * PayrollService handles all payroll-related API calls.
 * CRUD operations and payroll workflow (submit, approve, process, pay).
 */
public class PayrollService {

    private final HttpClientController httpClient;

    public PayrollService() {
        this.httpClient = new HttpClientController();
    }

    /**
     * Create a new payroll.
     */
    public ApiResponse createPayroll(int employeeId, String yearMonth, double salary,
                                        double dearnessAllowance, double houseRentAllowance,
                                        double otherAllowances, double incomeTax, double providentFund,
                                        double professionalTax, double otherDeductions, String notes, String status) {
        Map<String, Object> data = new HashMap<>();
        data.put("employeeId", employeeId);
        data.put("yearMonth", yearMonth);
        data.put("salary", salary);
        data.put("dearnessAllowance", dearnessAllowance);
        data.put("houseRentAllowance", houseRentAllowance);
        data.put("otherAllowances", otherAllowances);
        data.put("incomeTax", incomeTax);
        data.put("providentFund", providentFund);
        data.put("professionalTax", professionalTax);
        data.put("otherDeductions", otherDeductions);
        data.put("notes", notes);
        data.put("status", status);

        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll", data);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Get all payrolls.
     */
    public ApiResponse getAllPayrolls() {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll", null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get payroll by ID.
     */
    public ApiResponse getPayrollById(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/" + id, null);
        return httpClient.GET(request, Map.class);
    }

    /**
     * Get payrolls by employee.
     */
    public ApiResponse getPayrollsByEmployee(int employeeId) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/employee/" + employeeId, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get payrolls by status.
     */
    public ApiResponse getPayrollsByStatus(String status) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/by-status/" + status, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get payrolls by month.
     */
    public ApiResponse getPayrollsByMonth(String yearMonth) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/by-month/" + yearMonth, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Update payroll (DRAFT only).
     */
    public ApiResponse updatePayroll(int id, int employeeId, String yearMonth, double salary,
                                        double dearnessAllowance, double houseRentAllowance,
                                        double otherAllowances, double incomeTax, double providentFund,
                                        double professionalTax, double otherDeductions, String notes, String status) {
        Map<String, Object> data = new HashMap<>();
        data.put("employeeId", employeeId);
        data.put("yearMonth", yearMonth);
        data.put("salary", salary);
        data.put("dearnessAllowance", dearnessAllowance);
        data.put("houseRentAllowance", houseRentAllowance);
        data.put("otherAllowances", otherAllowances);
        data.put("incomeTax", incomeTax);
        data.put("providentFund", providentFund);
        data.put("professionalTax", professionalTax);
        data.put("otherDeductions", otherDeductions);
        data.put("notes", notes);
        data.put("status", status);

        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/" + id, data);
        return httpClient.PUT(request, Map.class);
    }

    /**
     * Delete payroll (DRAFT only).
     */
    public ApiResponse deletePayroll(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/" + id, null);
        return httpClient.DELETE(request, Map.class);
    }

    /**
     * Submit payroll for approval (DRAFT → PENDING_APPROVAL).
     */
    public ApiResponse submitPayroll(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/" + id + "/submit", null);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Approve payroll (PENDING_APPROVAL → APPROVED).
     */
    public ApiResponse approvePayroll(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/" + id + "/approve", null);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Process payroll (APPROVED → PROCESSED).
     */
    public ApiResponse processPayroll(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/" + id + "/process", null);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Pay payroll (PROCESSED → PAID).
     */
    public ApiResponse payPayroll(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/finance/payroll/" + id + "/pay", null);
        return httpClient.POST(request, Map.class);
    }
}
