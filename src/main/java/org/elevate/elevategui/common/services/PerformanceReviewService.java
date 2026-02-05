package org.elevate.elevategui.common.services;

import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * PerformanceReviewService handles all performance review-related API calls.
 * CRUD operations and filtering by employee/date.
 */
public class PerformanceReviewService {

    private final HttpClientController httpClient;

    public PerformanceReviewService() {
        this.httpClient = new HttpClientController();
    }

    /**
     * Create a new performance review.
     */
    public ApiResponse createPerformanceReview(int employeeId, String reviewerName, String reviewDate,
                                                  String rating, String workQuality, String communication,
                                                  String teamwork, String punctuality, String overallComments,
                                                  String improvementAreas, String strengths) {
        Map<String, Object> data = new HashMap<>();
        data.put("employeeId", employeeId);
        data.put("reviewerName", reviewerName);
        data.put("reviewDate", reviewDate);
        data.put("rating", rating);
        data.put("workQuality", workQuality);
        data.put("communication", communication);
        data.put("teamwork", teamwork);
        data.put("punctuality", punctuality);
        data.put("overallComments", overallComments);
        data.put("improvementAreas", improvementAreas);
        data.put("strengths", strengths);

        ApiRequest<Object> request = new ApiRequest<>("/hr/performance-reviews", data);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Get all performance reviews.
     */
    public ApiResponse getAllPerformanceReviews() {
        ApiRequest<Object> request = new ApiRequest<>("/hr/performance-reviews", null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get performance review by ID.
     */
    public ApiResponse getPerformanceReviewById(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/hr/performance-reviews/" + id, null);
        return httpClient.GET(request, Map.class);
    }

    /**
     * Get performance reviews for a specific employee.
     */
    public ApiResponse getPerformanceReviewsByEmployee(int employeeId) {
        ApiRequest<Object> request = new ApiRequest<>("/hr/performance-reviews/employee/" + employeeId, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Get performance reviews by date range.
     */
    public ApiResponse getPerformanceReviewsByDateRange(String startDate, String endDate) {
        String path = "/hr/performance-reviews/by-date-range?startDate=" + startDate + "&endDate=" + endDate;
        ApiRequest<Object> request = new ApiRequest<>(path, null);
        return httpClient.GETList(request, Map.class);
    }

    /**
     * Update performance review.
     */
    public ApiResponse updatePerformanceReview(int id, int employeeId, String reviewerName, String reviewDate,
                                                  String rating, String workQuality, String communication,
                                                  String teamwork, String punctuality, String overallComments,
                                                  String improvementAreas, String strengths) {
        Map<String, Object> data = new HashMap<>();
        data.put("employeeId", employeeId);
        data.put("reviewerName", reviewerName);
        data.put("reviewDate", reviewDate);
        data.put("rating", rating);
        data.put("workQuality", workQuality);
        data.put("communication", communication);
        data.put("teamwork", teamwork);
        data.put("punctuality", punctuality);
        data.put("overallComments", overallComments);
        data.put("improvementAreas", improvementAreas);
        data.put("strengths", strengths);

        ApiRequest<Object> request = new ApiRequest<>("/hr/performance-reviews/" + id, data);
        return httpClient.PUT(request, Map.class);
    }

    /**
     * Delete performance review.
     */
    public ApiResponse deletePerformanceReview(int id) {
        ApiRequest<Object> request = new ApiRequest<>("/hr/performance-reviews/" + id, null);
        return httpClient.DELETE(request, Map.class);
    }
}
