package com.example.legacy.dto;

import java.util.Objects;

public class ProjectDTO {

    private Long id;
    private String name;
    private String description;
    private String status;
    private Double budget;
    private String startDate;
    private String endDate;
    private String departmentName;
    private String projectManagerName;
    private Integer taskCount;
    private Integer completedTaskCount;

    public ProjectDTO() {
    }

    public ProjectDTO(Long id, String name, String description, String status,
                      Double budget, String startDate, String endDate,
                      String departmentName, String projectManagerName,
                      Integer taskCount, Integer completedTaskCount) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.budget = budget;
        this.startDate = startDate;
        this.endDate = endDate;
        this.departmentName = departmentName;
        this.projectManagerName = projectManagerName;
        this.taskCount = taskCount;
        this.completedTaskCount = completedTaskCount;
    }

    // --- Getters ---

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public Double getBudget() {
        return budget;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getProjectManagerName() {
        return projectManagerName;
    }

    public Integer getTaskCount() {
        return taskCount;
    }

    public Integer getCompletedTaskCount() {
        return completedTaskCount;
    }

    // --- Setters ---

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setBudget(Double budget) {
        this.budget = budget;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setProjectManagerName(String projectManagerName) {
        this.projectManagerName = projectManagerName;
    }

    public void setTaskCount(Integer taskCount) {
        this.taskCount = taskCount;
    }

    public void setCompletedTaskCount(Integer completedTaskCount) {
        this.completedTaskCount = completedTaskCount;
    }

    @Override
    public String toString() {
        return "ProjectDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", budget=" + budget +
                ", departmentName='" + departmentName + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProjectDTO that = (ProjectDTO) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
