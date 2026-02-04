package org.elevate.elevategui.common.backend;

public class ApiResponse<T> {
    String message;
    int code;
    T data;

    public ApiResponse() {
    }

    public ApiResponse(String message, int code, T data) {
        this.message = message;
        this.code = code;
        this.data = data;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }
    public T getData() {
        return this.data;
    }
    public void setCode(int code) {
        this.code = code;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public void setData(T data) {
        this.data = data;
    }



}
