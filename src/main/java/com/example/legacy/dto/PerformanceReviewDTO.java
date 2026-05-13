package com.example.legacy.dto;

import java.util.Objects;

public class PerformanceReviewDTO {

    private Long id;
    private Long employeeId;
    private String employeeName;
    private String reviewerName;
    private String reviewPeriod;
    private Integer rating;
    private String strengths;
    private String areasForImprovement;
    private String goals;
    private String managerComments;
    private String employeeComments;
    private String status;
    private String createdDate;
    private String submittedDate;

    public PerformanceReviewDTO() {
    }

    // --- Getters ---

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getReviewerName() {
        return reviewerName;
    }

    public String getReviewPeriod() {
        return reviewPeriod;
    }

    public Integer getRating() {
        return rating;
    }

    public String getStrengths() {
        return strengths;
    }

    public String getAreasForImprovement() {
        return areasForImprovement;
    }

    public String getGoals() {
        return goals;
    }

    public String getManagerComments() {
        return managerComments;
    }

    public String getEmployeeComments() {
        return employeeComments;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String getSubmittedDate() {
        return submittedDate;
    }

    // --- Setters ---

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setReviewerName(String reviewerName) {
        this.reviewerName = reviewerName;
    }

    public void setReviewPeriod(String reviewPeriod) {
        this.reviewPeriod = reviewPeriod;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public void setStrengths(String strengths) {
        this.strengths = strengths;
    }

    public void setAreasForImprovement(String areasForImprovement) {
        this.areasForImprovement = areasForImprovement;
    }

    public void setGoals(String goals) {
        this.goals = goals;
    }

    public void setManagerComments(String managerComments) {
        this.managerComments = managerComments;
    }

    public void setEmployeeComments(String employeeComments) {
        this.employeeComments = employeeComments;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public void setSubmittedDate(String submittedDate) {
        this.submittedDate = submittedDate;
    }

    @Override
    public String toString() {
        return "PerformanceReviewDTO{" +
                "id=" + id +
                ", employeeName='" + employeeName + '\'' +
                ", reviewPeriod='" + reviewPeriod + '\'' +
                ", rating=" + rating +
                ", status='" + status + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PerformanceReviewDTO that = (PerformanceReviewDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
