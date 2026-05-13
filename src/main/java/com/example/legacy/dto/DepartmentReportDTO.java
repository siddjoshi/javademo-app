package com.example.legacy.dto;

import java.util.Objects;

public class DepartmentReportDTO {

    private String departmentName;
    private Integer employeeCount;
    private Double totalSalaryBudget;
    private Double averageSalary;
    private Double minSalary;
    private Double maxSalary;
    private Integer activeProjectCount;
    private Integer pendingTimeOffRequests;
    private Double averagePerformanceRating;

    public DepartmentReportDTO() {
    }

    // --- Getters ---

    public String getDepartmentName() {
        return departmentName;
    }

    public Integer getEmployeeCount() {
        return employeeCount;
    }

    public Double getTotalSalaryBudget() {
        return totalSalaryBudget;
    }

    public Double getAverageSalary() {
        return averageSalary;
    }

    public Double getMinSalary() {
        return minSalary;
    }

    public Double getMaxSalary() {
        return maxSalary;
    }

    public Integer getActiveProjectCount() {
        return activeProjectCount;
    }

    public Integer getPendingTimeOffRequests() {
        return pendingTimeOffRequests;
    }

    public Double getAveragePerformanceRating() {
        return averagePerformanceRating;
    }

    // --- Setters ---

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setEmployeeCount(Integer employeeCount) {
        this.employeeCount = employeeCount;
    }

    public void setTotalSalaryBudget(Double totalSalaryBudget) {
        this.totalSalaryBudget = totalSalaryBudget;
    }

    public void setAverageSalary(Double averageSalary) {
        this.averageSalary = averageSalary;
    }

    public void setMinSalary(Double minSalary) {
        this.minSalary = minSalary;
    }

    public void setMaxSalary(Double maxSalary) {
        this.maxSalary = maxSalary;
    }

    public void setActiveProjectCount(Integer activeProjectCount) {
        this.activeProjectCount = activeProjectCount;
    }

    public void setPendingTimeOffRequests(Integer pendingTimeOffRequests) {
        this.pendingTimeOffRequests = pendingTimeOffRequests;
    }

    public void setAveragePerformanceRating(Double averagePerformanceRating) {
        this.averagePerformanceRating = averagePerformanceRating;
    }

    @Override
    public String toString() {
        return "DepartmentReportDTO{" +
                "departmentName='" + departmentName + '\'' +
                ", employeeCount=" + employeeCount +
                ", averageSalary=" + averageSalary +
                ", activeProjectCount=" + activeProjectCount +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DepartmentReportDTO that = (DepartmentReportDTO) o;
        return Objects.equals(departmentName, that.departmentName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(departmentName);
    }
}
