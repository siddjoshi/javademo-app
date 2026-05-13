package com.example.legacy.controller;

import com.example.legacy.model.Department;
import com.example.legacy.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<Department>> getAllDepartments(HttpServletRequest request) {
        List<Department> departments = departmentService.getAllDepartments();
        return new ResponseEntity<List<Department>>(departments, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        Department department = departmentService.getDepartmentById(id);
        return new ResponseEntity<Department>(department, HttpStatus.OK);
    }

    @RequestMapping(value = "", method = RequestMethod.POST)
    public ResponseEntity<Department> createDepartment(@Valid @RequestBody Department department,
                                                        HttpServletRequest request) {
        Department savedDepartment = departmentService.createDepartment(department);
        return new ResponseEntity<Department>(savedDepartment, HttpStatus.CREATED);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<Department> updateDepartment(@PathVariable Long id,
                                                        @Valid @RequestBody Department departmentDetails) {
        Department updatedDepartment = departmentService.updateDepartment(id, departmentDetails);
        return new ResponseEntity<Department>(updatedDepartment, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Map<String, Boolean>> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        Map<String, Boolean> response = new HashMap<String, Boolean>();
        response.put("deleted", Boolean.TRUE);
        return new ResponseEntity<Map<String, Boolean>>(response, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}/summary", method = RequestMethod.GET)
    public ResponseEntity<Map<String, String>> getDepartmentSummary(@PathVariable Long id) {
        Department department = departmentService.getDepartmentById(id);
        String summary = departmentService.getDepartmentSummary(department);
        Map<String, String> response = new HashMap<String, String>();
        response.put("summary", summary);
        return new ResponseEntity<Map<String, String>>(response, HttpStatus.OK);
    }
}
