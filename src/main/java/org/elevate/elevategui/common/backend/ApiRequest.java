package org.elevate.elevategui.common.backend;

public class ApiRequest<T> {

    T data;
    String path;

    public ApiRequest(T data, String path) {
        this.data = data;
        this.path = path;
    }

    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
    public String getPath() {
        return path;
    }
    public void setPath(String path) {
        this.path = path;
    }

}
