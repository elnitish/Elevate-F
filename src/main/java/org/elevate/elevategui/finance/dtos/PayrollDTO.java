package org.elevate.elevategui.finance.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Payroll Data Transfer Object for payroll management.
 */
public class PayrollDTO {

    @JsonProperty("payrollId")
    private Integer payrollId;

    @JsonProperty("tenantId")
    private String tenantId;

    @JsonProperty("employeeId")
    private Integer employeeId;

    @JsonProperty("employeeName")
    private String employeeName;

    @JsonProperty("yearMonth")
    private String yearMonth;

    @JsonProperty("salary")
    private Double salary;

    @JsonProperty("basic")
    private Double basic;

    @JsonProperty("dearnessAllowance")
    private Double dearnessAllowance;

    @JsonProperty("houseRentAllowance")
    private Double houseRentAllowance;

    @JsonProperty("otherAllowances")
    private Double otherAllowances;

    @JsonProperty("grossSalary")
    private Double grossSalary;

    @JsonProperty("incomeTax")
    private Double incomeTax;

    @JsonProperty("providentFund")
    private Double providentFund;

    @JsonProperty("professionalTax")
    private Double professionalTax;

    @JsonProperty("otherDeductions")
    private Double otherDeductions;

    @JsonProperty("netSalary")
    private Double netSalary;

    @JsonProperty("status")
    private String status;

    @JsonProperty("paymentDate")
    private String paymentDate;

    @JsonProperty("notes")
    private String notes;

    @JsonProperty("createdAt")
    private String createdAt;

    // Constructors
    public PayrollDTO() {}

    public PayrollDTO(Integer employeeId, String yearMonth, Double salary, Double dearnessAllowance,
                      Double houseRentAllowance, Double otherAllowances, Double incomeTax,
                      Double providentFund, Double professionalTax, Double otherDeductions, String notes, String status) {
        this.employeeId = employeeId;
        this.yearMonth = yearMonth;
        this.salary = salary;
        this.dearnessAllowance = dearnessAllowance;
        this.houseRentAllowance = houseRentAllowance;
        this.otherAllowances = otherAllowances;
        this.incomeTax = incomeTax;
        this.providentFund = providentFund;
        this.professionalTax = professionalTax;
        this.otherDeductions = otherDeductions;
        this.notes = notes;
        this.status = status;
    }

    // Getters & Setters
    public Integer getPayrollId() { return payrollId; }
    public void setPayrollId(Integer payrollId) { this.payrollId = payrollId; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Integer getEmployeeId() { return employeeId; }
    public void setEmployeeId(Integer employeeId) { this.employeeId = employeeId; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public String getYearMonth() { return yearMonth; }
    public void setYearMonth(String yearMonth) { this.yearMonth = yearMonth; }

    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }

    public Double getBasic() { return basic; }
    public void setBasic(Double basic) { this.basic = basic; }

    public Double getDearnessAllowance() { return dearnessAllowance; }
    public void setDearnessAllowance(Double dearnessAllowance) { this.dearnessAllowance = dearnessAllowance; }

    public Double getHouseRentAllowance() { return houseRentAllowance; }
    public void setHouseRentAllowance(Double houseRentAllowance) { this.houseRentAllowance = houseRentAllowance; }

    public Double getOtherAllowances() { return otherAllowances; }
    public void setOtherAllowances(Double otherAllowances) { this.otherAllowances = otherAllowances; }

    public Double getGrossSalary() { return grossSalary; }
    public void setGrossSalary(Double grossSalary) { this.grossSalary = grossSalary; }

    public Double getIncomeTax() { return incomeTax; }
    public void setIncomeTax(Double incomeTax) { this.incomeTax = incomeTax; }

    public Double getProvidentFund() { return providentFund; }
    public void setProvidentFund(Double providentFund) { this.providentFund = providentFund; }

    public Double getProfessionalTax() { return professionalTax; }
    public void setProfessionalTax(Double professionalTax) { this.professionalTax = professionalTax; }

    public Double getOtherDeductions() { return otherDeductions; }
    public void setOtherDeductions(Double otherDeductions) { this.otherDeductions = otherDeductions; }

    public Double getNetSalary() { return netSalary; }
    public void setNetSalary(Double netSalary) { this.netSalary = netSalary; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPaymentDate() { return paymentDate; }
    public void setPaymentDate(String paymentDate) { this.paymentDate = paymentDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "PayrollDTO{" +
                "payrollId=" + payrollId +
                ", employeeId=" + employeeId +
                ", yearMonth='" + yearMonth + '\'' +
                ", netSalary=" + netSalary +
                ", status='" + status + '\'' +
                '}';
    }
}
