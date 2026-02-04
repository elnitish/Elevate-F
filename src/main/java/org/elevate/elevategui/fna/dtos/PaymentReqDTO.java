package org.elevate.elevategui.fna.dtos;

import java.math.BigDecimal;

public class PaymentReqDTO {
    private Long invoiceId;
    private Long customerId;
    private BigDecimal amount;
    private String method;
    private String transactionRef;

    // Constructors
    public PaymentReqDTO() {}

    public PaymentReqDTO(Long invoiceId, Long customerId, BigDecimal amount, String method, String transactionRef) {
        this.invoiceId = invoiceId;
        this.customerId = customerId;
        this.amount = amount;
        this.method = method;
        this.transactionRef = transactionRef;
    }

    // Getters and Setters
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
