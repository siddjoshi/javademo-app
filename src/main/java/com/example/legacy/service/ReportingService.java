package com.example.legacy.service;

import com.example.legacy.dto.DepartmentReportDTO;
import com.example.legacy.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional(readOnly = true)
public class ReportingService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private TimeOffRequestRepository timeOffRequestRepository;

    @Autowired
    private PerformanceReviewRepository performanceReviewRepository;

    /**
     * Legacy: generate department report using manual iteration and calculation
     */
    public DepartmentReportDTO getDepartmentReport(String departmentName) {
        DepartmentReportDTO report = new DepartmentReportDTO();
        report.setDepartmentName(departmentName);

        // Employee stats
        List<Employee> employees = employeeRepository.findByDepartmentName(departmentName);
        report.setEmployeeCount(Integer.valueOf(employees.size()));

        double totalSalary = 0.0;
        double minSalary = Double.MAX_VALUE;
        double maxSalary = Double.MIN_VALUE;

        for (int i = 0; i < employees.size(); i++) {
            Employee emp = employees.get(i);
            if (emp.getSalary() != null) {
                double salary = emp.getSalary().doubleValue();
                totalSalary = totalSalary + salary;
                if (salary < minSalary) {
                    minSalary = salary;
                }
                if (salary > maxSalary) {
                    maxSalary = salary;
                }
            }
        }

        report.setTotalSalaryBudget(Double.valueOf(totalSalary));
        if (employees.size() > 0) {
            report.setAverageSalary(Double.valueOf(totalSalary / employees.size()));
            report.setMinSalary(Double.valueOf(minSalary));
            report.setMaxSalary(Double.valueOf(maxSalary));
        } else {
            report.setAverageSalary(Double.valueOf(0.0));
            report.setMinSalary(Double.valueOf(0.0));
            report.setMaxSalary(Double.valueOf(0.0));
        }

        // Project stats
        List<Project> activeProjects = projectRepository.findByStatusAndDepartment(
                Project.STATUS_ACTIVE, departmentName);
        report.setActiveProjectCount(Integer.valueOf(activeProjects.size()));

        // Time off stats
        List<TimeOffRequest> pendingRequests = timeOffRequestRepository.findByStatus(
                TimeOffRequest.STATUS_PENDING);
        int deptPendingRequests = 0;
        for (TimeOffRequest request : pendingRequests) {
            if (departmentName.equals(request.getEmployeeName())) {
                deptPendingRequests = deptPendingRequests + 1;
            }
        }
        report.setPendingTimeOffRequests(Integer.valueOf(deptPendingRequests));

        // Performance review stats
        List<PerformanceReview> reviews = performanceReviewRepository.findAll();
        double totalRating = 0.0;
        int reviewCount = 0;
        for (PerformanceReview review : reviews) {
            if (departmentName.equals(review.getEmployeeName()) && review.getRating() != null) {
                totalRating = totalRating + review.getRating().doubleValue();
                reviewCount = reviewCount + 1;
            }
        }
        if (reviewCount > 0) {
            report.setAveragePerformanceRating(Double.valueOf(totalRating / reviewCount));
        } else {
            report.setAveragePerformanceRating(Double.valueOf(0.0));
        }

        return report;
    }

    /**
     * Legacy: generate reports for all departments using manual iteration
     */
    public List<DepartmentReportDTO> getAllDepartmentReports() {
        List<Department> departments = departmentRepository.findAll();
        List<DepartmentReportDTO> reports = new ArrayList<DepartmentReportDTO>();
        for (Department dept : departments) {
            reports.add(getDepartmentReport(dept.getName()));
        }
        return reports;
    }

    /**
     * Legacy: generate org-wide salary summary using string concatenation
     */
    public Map<String, Object> getOrganizationSummary() {
        Map<String, Object> summary = new HashMap<String, Object>();

        List<Employee> allEmployees = employeeRepository.findAll();
        summary.put("totalEmployees", Integer.valueOf(allEmployees.size()));

        double totalSalary = 0.0;
        for (int i = 0; i < allEmployees.size(); i++) {
            Employee emp = allEmployees.get(i);
            if (emp.getSalary() != null) {
                totalSalary = totalSalary + emp.getSalary().doubleValue();
            }
        }
        summary.put("totalSalaryExpense", Double.valueOf(totalSalary));
        if (allEmployees.size() > 0) {
            summary.put("averageSalary", Double.valueOf(totalSalary / allEmployees.size()));
        }

        List<Department> departments = departmentRepository.findAll();
        summary.put("totalDepartments", Integer.valueOf(departments.size()));

        List<Project> allProjects = projectRepository.findAll();
        summary.put("totalProjects", Integer.valueOf(allProjects.size()));

        int activeProjects = 0;
        for (Project project : allProjects) {
            if (Project.STATUS_ACTIVE.equals(project.getStatus())) {
                activeProjects = activeProjects + 1;
            }
        }
        summary.put("activeProjects", Integer.valueOf(activeProjects));

        List<TimeOffRequest> pendingRequests = timeOffRequestRepository.findPendingRequests();
        summary.put("pendingTimeOffRequests", Integer.valueOf(pendingRequests.size()));

        return summary;
    }

    /**
     * Legacy: salary distribution by bracket
     */
    public Map<String, Integer> getSalaryDistribution() {
        List<Employee> allEmployees = employeeRepository.findAll();
        Map<String, Integer> distribution = new HashMap<String, Integer>();
        distribution.put("0-25000", Integer.valueOf(0));
        distribution.put("25001-50000", Integer.valueOf(0));
        distribution.put("50001-75000", Integer.valueOf(0));
        distribution.put("75001-100000", Integer.valueOf(0));
        distribution.put("100001+", Integer.valueOf(0));

        for (Employee emp : allEmployees) {
            if (emp.getSalary() != null) {
                double salary = emp.getSalary().doubleValue();
                String bracket;
                if (salary <= 25000) {
                    bracket = "0-25000";
                } else if (salary <= 50000) {
                    bracket = "25001-50000";
                } else if (salary <= 75000) {
                    bracket = "50001-75000";
                } else if (salary <= 100000) {
                    bracket = "75001-100000";
                } else {
                    bracket = "100001+";
                }
                Integer count = distribution.get(bracket);
                distribution.put(bracket, Integer.valueOf(count.intValue() + 1));
            }
        }

        return distribution;
    }

    /**
     * Legacy: headcount by department
     */
    public Map<String, Integer> getHeadcountByDepartment() {
        List<Employee> allEmployees = employeeRepository.findAll();
        Map<String, Integer> headcount = new HashMap<String, Integer>();

        for (Employee emp : allEmployees) {
            String deptName = emp.getDepartmentName();
            if (deptName != null) {
                if (headcount.containsKey(deptName)) {
                    Integer currentCount = headcount.get(deptName);
                    headcount.put(deptName, Integer.valueOf(currentCount.intValue() + 1));
                } else {
                    headcount.put(deptName, Integer.valueOf(1));
                }
            }
        }

        return headcount;
    }

    /**
     * Legacy: project status summary
     */
    public Map<String, Integer> getProjectStatusSummary() {
        List<Project> allProjects = projectRepository.findAll();
        Map<String, Integer> statusSummary = new HashMap<String, Integer>();

        for (Project project : allProjects) {
            String status = project.getStatus();
            if (statusSummary.containsKey(status)) {
                Integer currentCount = statusSummary.get(status);
                statusSummary.put(status, Integer.valueOf(currentCount.intValue() + 1));
            } else {
                statusSummary.put(status, Integer.valueOf(1));
            }
        }

        return statusSummary;
    }
}
