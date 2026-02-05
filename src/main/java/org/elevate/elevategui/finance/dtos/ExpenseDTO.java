package org.elevate.elevategui.finance.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Expense Data Transfer Object for expense management.
 */
public class ExpenseDTO {

    @JsonProperty("expenseId")
    private Integer expenseId;

    @JsonProperty("tenantId")
    private String tenantId;

    @JsonProperty("amount")
    private Double amount;

    @JsonProperty("category")
    private String category;

    @JsonProperty("description")
    private String description;

    @JsonProperty("expenseDate")
    private String expenseDate;

    @JsonProperty("status")
    private String status;

    @JsonProperty("referenceNumber")
    private String referenceNumber;

    @JsonProperty("createdBy")
    private String createdBy;

    @JsonProperty("createdAt")
    private String createdAt;

    @JsonProperty("updatedAt")
    private String updatedAt;

    // Constructors
    public ExpenseDTO() {}

    public ExpenseDTO(Double amount, String category, String description, String expenseDate,
                      String referenceNumber, String status) {
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.expenseDate = expenseDate;
        this.referenceNumber = referenceNumber;
        this.status = status;
    }

    // Getters & Setters
    public Integer getExpenseId() { return expenseId; }
    public void setExpenseId(Integer expenseId) { this.expenseId = expenseId; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getExpenseDate() { return expenseDate; }
    public void setExpenseDate(String expenseDate) { this.expenseDate = expenseDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getReferenceNumber() { return referenceNumber; }
    public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "ExpenseDTO{" +
                "expenseId=" + expenseId +
                ", amount=" + amount +
                ", category='" + category + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
