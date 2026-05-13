package com.example.legacy.controller;

import com.example.legacy.dto.DepartmentReportDTO;
import com.example.legacy.service.ReportingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportingController {

    @Autowired
    private ReportingService reportingService;

    @RequestMapping(value = "/organization", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Object>> getOrganizationSummary() {
        Map<String, Object> summary = reportingService.getOrganizationSummary();
        return new ResponseEntity<Map<String, Object>>(summary, HttpStatus.OK);
    }

    @RequestMapping(value = "/departments", method = RequestMethod.GET)
    public ResponseEntity<List<DepartmentReportDTO>> getAllDepartmentReports() {
        List<DepartmentReportDTO> reports = reportingService.getAllDepartmentReports();
        return new ResponseEntity<List<DepartmentReportDTO>>(reports, HttpStatus.OK);
    }

    @RequestMapping(value = "/departments/{departmentName}", method = RequestMethod.GET)
    public ResponseEntity<DepartmentReportDTO> getDepartmentReport(
            @PathVariable String departmentName) {
        DepartmentReportDTO report = reportingService.getDepartmentReport(departmentName);
        return new ResponseEntity<DepartmentReportDTO>(report, HttpStatus.OK);
    }

    @RequestMapping(value = "/salary-distribution", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Integer>> getSalaryDistribution() {
        Map<String, Integer> distribution = reportingService.getSalaryDistribution();
        return new ResponseEntity<Map<String, Integer>>(distribution, HttpStatus.OK);
    }

    @RequestMapping(value = "/headcount", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Integer>> getHeadcountByDepartment() {
        Map<String, Integer> headcount = reportingService.getHeadcountByDepartment();
        return new ResponseEntity<Map<String, Integer>>(headcount, HttpStatus.OK);
    }

    @RequestMapping(value = "/project-status", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Integer>> getProjectStatusSummary() {
        Map<String, Integer> statusSummary = reportingService.getProjectStatusSummary();
        return new ResponseEntity<Map<String, Integer>>(statusSummary, HttpStatus.OK);
    }
}
