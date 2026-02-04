package org.elevate.elevategui.fna.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentResDTO {
    private String id;
    private String tenantId;
    private Long invoiceId;
    private Long customerId;
    private BigDecimal amount;
    private LocalDateTime paymentDate;
    private String method;
    private String transactionRef;

    // Constructors
    public PaymentResDTO() {}

    public PaymentResDTO(String id, String tenantId, Long invoiceId, Long customerId, 
                        BigDecimal amount, LocalDateTime paymentDate, String method, 
                        String transactionRef) {
        this.id = id;
        this.tenantId = tenantId;
        this.invoiceId = invoiceId;
        this.customerId = customerId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.method = method;
        this.transactionRef = transactionRef;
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

    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }
}
