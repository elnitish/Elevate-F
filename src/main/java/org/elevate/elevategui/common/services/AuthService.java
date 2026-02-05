package org.elevate.elevategui.common.services;

import org.elevate.elevategui.common.backend.ApiRequest;
import org.elevate.elevategui.common.backend.ApiResponse;
import org.elevate.elevategui.common.backend.HttpClientController;
import org.elevate.elevategui.common.backend.SessionManager;

import java.util.HashMap;
import java.util.Map;

/**
 * AuthService handles all authentication-related API calls.
 * Manages tenant registration, user login, token validation, and logout.
 */
public class AuthService {

    private final HttpClientController httpClient;

    public AuthService() {
        this.httpClient = new HttpClientController();
    }

    /**
     * Register a new tenant.
     */
    public ApiResponse registerTenant(String name, String email, String username, String password) {
        Map<String, Object> data = new HashMap<>();
        data.put("name", name);
        data.put("email", email);
        data.put("username", username);
        data.put("password", password);

        ApiRequest<Object> request = new ApiRequest<>("/auth/register", data);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Login a user and retrieve session token.
     */
    public ApiResponse login(String username, String password, String tenantId) {
        Map<String, Object> data = new HashMap<>();
        data.put("username", username);
        data.put("password", password);
        data.put("tenantId", tenantId);

        ApiRequest<Object> request = new ApiRequest<>("/auth/userLogin", data);
        ApiResponse response = httpClient.POST(request, Map.class);

        // Store session token if login successful
        if (response.getCode() == 200 && response.getData() instanceof Map) {
            Map<?, ?> responseData = (Map<?, ?>) response.getData();
            String sessionToken = (String) responseData.get("sessionToken");
            if (sessionToken != null) {
                SessionManager.setSessionKey(sessionToken);
            }
        }

        return response;
    }

    /**
     * Create a new user (admin only).
     */
    public ApiResponse createUser(String username, String email, String role, String password) {
        Map<String, Object> data = new HashMap<>();
        data.put("username", username);
        data.put("email", email);
        data.put("role", role);
        data.put("password", password);

        ApiRequest<Object> request = new ApiRequest<>("/auth/users", data);
        return httpClient.POST(request, Map.class);
    }

    /**
     * Validate current session token.
     */
    public ApiResponse validateToken() {
        ApiRequest<Object> request = new ApiRequest<>("/auth/validate-token", null);
        return httpClient.GET(request, Map.class);
    }

    /**
     * Logout user and clear session.
     */
    public ApiResponse logout() {
        ApiRequest<Object> request = new ApiRequest<>("/auth/logout", null);
        ApiResponse response = httpClient.POST(request, Map.class);

        // Clear session token on successful logout
        if (response.getCode() == 200) {
            SessionManager.clearSessionKey();
        }

        return response;
    }
}
