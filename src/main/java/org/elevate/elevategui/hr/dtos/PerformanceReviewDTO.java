package org.elevate.elevategui.hr.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Performance Review Data Transfer Object for performance management.
 */
public class PerformanceReviewDTO {

    @JsonProperty("id")
    private Integer id;

    @JsonProperty("tenantId")
    private String tenantId;

    @JsonProperty("employeeId")
    private Integer employeeId;

    @JsonProperty("employeeName")
    private String employeeName;

    @JsonProperty("reviewerName")
    private String reviewerName;

    @JsonProperty("reviewDate")
    private String reviewDate;

    @JsonProperty("rating")
    private String rating;

    @JsonProperty("workQuality")
    private String workQuality;

    @JsonProperty("communication")
    private String communication;

    @JsonProperty("teamwork")
    private String teamwork;

    @JsonProperty("punctuality")
    private String punctuality;

    @JsonProperty("overallComments")
    private String overallComments;

    @JsonProperty("improvementAreas")
    private String improvementAreas;

    @JsonProperty("strengths")
    private String strengths;

    @JsonProperty("createdAt")
    private String createdAt;

    // Constructors
    public PerformanceReviewDTO() {}

    public PerformanceReviewDTO(Integer employeeId, String reviewerName, String reviewDate,
                                String rating, String workQuality, String communication,
                                String teamwork, String punctuality, String overallComments,
                                String improvementAreas, String strengths) {
        this.employeeId = employeeId;
        this.reviewerName = reviewerName;
        this.reviewDate = reviewDate;
        this.rating = rating;
        this.workQuality = workQuality;
        this.communication = communication;
        this.teamwork = teamwork;
        this.punctuality = punctuality;
        this.overallComments = overallComments;
        this.improvementAreas = improvementAreas;
        this.strengths = strengths;
    }

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Integer getEmployeeId() { return employeeId; }
    public void setEmployeeId(Integer employeeId) { this.employeeId = employeeId; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public String getReviewerName() { return reviewerName; }
    public void setReviewerName(String reviewerName) { this.reviewerName = reviewerName; }

    public String getReviewDate() { return reviewDate; }
    public void setReviewDate(String reviewDate) { this.reviewDate = reviewDate; }

    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }

    public String getWorkQuality() { return workQuality; }
    public void setWorkQuality(String workQuality) { this.workQuality = workQuality; }

    public String getCommunication() { return communication; }
    public void setCommunication(String communication) { this.communication = communication; }

    public String getTeamwork() { return teamwork; }
    public void setTeamwork(String teamwork) { this.teamwork = teamwork; }

    public String getPunctuality() { return punctuality; }
    public void setPunctuality(String punctuality) { this.punctuality = punctuality; }

    public String getOverallComments() { return overallComments; }
    public void setOverallComments(String overallComments) { this.overallComments = overallComments; }

    public String getImprovementAreas() { return improvementAreas; }
    public void setImprovementAreas(String improvementAreas) { this.improvementAreas = improvementAreas; }

    public String getStrengths() { return strengths; }
    public void setStrengths(String strengths) { this.strengths = strengths; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "PerformanceReviewDTO{" +
                "id=" + id +
                ", employeeId=" + employeeId +
                ", rating='" + rating + '\'' +
                '}';
    }
}
