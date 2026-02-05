package org.elevate.elevategui.common.services;

import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeaveService handles all leave request-related API calls.
 * CRUD operations, filtering, and approval workflows.
 */
public class LeaveService {

    private final HttpClientController httpClient;

    public LeaveService() {
        this.httpClient = new HttpClientController();
    }

    /**
     * Create a new leave request.
     */
    public ApiResponse createLeaveRequest(int employeeId, String leaveType, String startDate,
                                             String endDate, String reason, String status) {
        Map<String, Object> data = new HashMap<>();
        data.put("employeeId", employeeId);
        data.put("leaveType", leaveType);
        data.put("startDate", startDate);
        data.put("endDate", endDate);
        data.put("reason", reason);
        data.put("status", status);

        ApiRequest<Object> request = new ApiRequest<>("/hr/leaves", data);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Get all leave requests.
     */
    public ApiResponse getAllLeaves() {
        ApiRequest<Object> request = new ApiRequest<>("/hr/leaves", null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get leave by ID.
     */
    public ApiResponse getLeaveById(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/hr/leaves/" + id, null);
        return httpClient.GET(request, Map.class);
    }

    /**
     * Get leaves for a specific employee.
     */
    public ApiResponse getLeavesByEmployee(int employeeId) {
        ApiRequest<Object> request = new ApiRequest<>("/hr/leaves/employee/" + employeeId, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get leaves by employee and status.
     */
    public ApiResponse getLeavesByEmployeeAndStatus(int employeeId, String status) {
        ApiRequest<Object> request = new ApiRequest<>("/hr/leaves/employee/" + employeeId + "/status/" + status, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get leaves by date range.
     */
    public ApiResponse getLeavesByDateRange(String startDate, String endDate) {
        String path = "/hr/leaves/by-date-range?startDate=" + startDate + "&endDate=" + endDate;
        ApiRequest<Object> request = new ApiRequest<>(path, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Update leave request (PENDING only).
     */
    public ApiResponse updateLeaveRequest(int id, int employeeId, String leaveType, String startDate,
                                             String endDate, String reason, String status) {
        Map<String, Object> data = new HashMap<>();
        data.put("employeeId", employeeId);
        data.put("leaveType", leaveType);
        data.put("startDate", startDate);
        data.put("endDate", endDate);
        data.put("reason", reason);
        data.put("status", status);

        ApiRequest<Object> request = new ApiRequest<>("/hr/leaves/" + id, data);
        return httpClient.PUT(request, Map.class);
    }

    /**
     * Delete leave request (PENDING only).
     */
    public ApiResponse deleteLeaveRequest(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/hr/leaves/" + id, null);
        return httpClient.DELETE(request, Map.class);
    }

    /**
     * Approve leave request.
     */
    public ApiResponse approveLeave(int id, String approvedBy, String comments) {
        String path = "/hr/leaves/" + id + "/approve?approvedBy=" + approvedBy + "&comments=" + encodeUrl(comments);
        ApiRequest<Object> request = new ApiRequest<>(path, null);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Reject leave request.
     */
    public ApiResponse rejectLeave(int id, String approvedBy, String comments) {
        String path = "/hr/leaves/" + id + "/reject?approvedBy=" + approvedBy + "&comments=" + encodeUrl(comments);
        ApiRequest<Object> request = new ApiRequest<>(path, null);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Simple URL encoding for query parameters.
     */
    private String encodeUrl(String str) {
        return str.replace(" ", "%20").replace("&", "%26").replace("?", "%3F");
    }
}
