package org.elevate.elevategui.insc.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class PurchaseOrderResDTO {

    private String id;
    private String tenantId;
    private String supplierId;
    private LocalDate orderDate;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<PurchaseOrderItemResDTO> items;

    // Default constructor
    public PurchaseOrderResDTO() {
    }

    // Parameterized constructor
    public PurchaseOrderResDTO(String id, String tenantId, String supplierId, LocalDate orderDate, String status,
                               LocalDateTime createdAt, LocalDateTime updatedAt, List<PurchaseOrderItemResDTO> items) {
        this.id = id;
        this.tenantId = tenantId;
        this.supplierId = supplierId;
        this.orderDate = orderDate;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.items = items;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<PurchaseOrderItemResDTO> getItems() {
        return items;
    }

    public void setItems(List<PurchaseOrderItemResDTO> items) {
        this.items = items;
    }
}
