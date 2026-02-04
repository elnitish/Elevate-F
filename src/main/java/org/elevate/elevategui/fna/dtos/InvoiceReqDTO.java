package org.elevate.elevategui.fna.dtos;

import java.util.List;

public class InvoiceReqDTO {
    private String name;
    private String email;
    private String phone;
    private Long customerId;
    private String date;
    private String status;
    private List<InvoiceItemReqDTO> items;

    // Constructors
    public InvoiceReqDTO() {}

    public InvoiceReqDTO(String name, String email, String phone, Long customerId, 
                         String date, String status, List<InvoiceItemReqDTO> items) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.customerId = customerId;
        this.date = date;
        this.status = status;
        this.items = items;
    }

    // Getters and Setters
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

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<InvoiceItemReqDTO> getItems() {
        return items;
    }

    public void setItems(List<InvoiceItemReqDTO> items) {
        this.items = items;
    }
}
