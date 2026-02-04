package org.elevate.elevategui.fna.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class InvoiceResDTO {
    private Long invoiceId;
    private String tenantId;
    private Long customerId;
    private String name;
    private String email;
    private String phone;
    private String status;
    private BigDecimal totalAmount;
    private BigDecimal remainingAmount;
    private LocalDate date;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<InvoiceItemResDTO> invoiceItemResDTOS;

    // Constructors
    public InvoiceResDTO() {}

    public InvoiceResDTO(Long invoiceId, String tenantId, Long customerId, String name, 
                        String email, String phone, String status, BigDecimal totalAmount, 
                        BigDecimal remainingAmount, LocalDate date, LocalDateTime createdAt, 
                        LocalDateTime updatedAt, List<InvoiceItemResDTO> invoiceItemResDTOS) {
        this.invoiceId = invoiceId;
        this.tenantId = tenantId;
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.status = status;
        this.totalAmount = totalAmount;
        this.remainingAmount = remainingAmount;
        this.date = date;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.invoiceItemResDTOS = invoiceItemResDTOS;
    }

    // Getters and Setters
    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(BigDecimal remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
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

    public List<InvoiceItemResDTO> getInvoiceItemResDTOS() {
        return invoiceItemResDTOS;
    }

    public void setInvoiceItemResDTOS(List<InvoiceItemResDTO> invoiceItemResDTOS) {
        this.invoiceItemResDTOS = invoiceItemResDTOS;
    }
}
