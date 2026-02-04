package org.elevate.elevategui.insc.dtos;

import java.math.BigDecimal;

public class ProductReqDTO {

    private String categoryId;
    private String name;
    private String description;
    private BigDecimal costPrice;
    private BigDecimal sellingPrice;

    // Default constructor
    public ProductReqDTO() {
    }

    // Parameterized constructor
    public ProductReqDTO(String categoryId, String name, String description,
                         BigDecimal costPrice, BigDecimal sellingPrice) {
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;
        this.costPrice = costPrice;
        this.sellingPrice = sellingPrice;
    }

    // Getters and Setters
    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }

    public void setCostPrice(BigDecimal costPrice) {
        this.costPrice = costPrice;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        this.sellingPrice = sellingPrice;
    }
}
