package com.example.legacy.controller;

import com.example.legacy.dto.EmployeeDTO;
import com.example.legacy.model.Employee;
import com.example.legacy.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(HttpServletRequest request) {
        List<Employee> employees = employeeService.getAllEmployees();
        List<EmployeeDTO> dtoList = employeeService.convertToDTOList(employees);
        return new ResponseEntity<List<EmployeeDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        EmployeeDTO dto = employeeService.convertToDTO(employee);
        return new ResponseEntity<EmployeeDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "", method = RequestMethod.POST)
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody Employee employee,
                                                       HttpServletRequest request) {
        Employee savedEmployee = employeeService.createEmployee(employee);
        EmployeeDTO dto = employeeService.convertToDTO(savedEmployee);
        return new ResponseEntity<EmployeeDTO>(dto, HttpStatus.CREATED);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable Long id,
                                                       @Valid @RequestBody Employee employeeDetails) {
        Employee updatedEmployee = employeeService.updateEmployee(id, employeeDetails);
        EmployeeDTO dto = employeeService.convertToDTO(updatedEmployee);
        return new ResponseEntity<EmployeeDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Map<String, Boolean>> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        Map<String, Boolean> response = new HashMap<String, Boolean>();
        response.put("deleted", Boolean.TRUE);
        return new ResponseEntity<Map<String, Boolean>>(response, HttpStatus.OK);
    }

    @RequestMapping(value = "/department/{departmentName}", method = RequestMethod.GET)
    public ResponseEntity<List<EmployeeDTO>> getEmployeesByDepartment(
            @PathVariable String departmentName) {
        List<Employee> employees = employeeService.findByDepartment(departmentName);
        List<EmployeeDTO> dtoList = employeeService.convertToDTOList(employees);
        return new ResponseEntity<List<EmployeeDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/salary-range", method = RequestMethod.GET)
    public ResponseEntity<List<EmployeeDTO>> getEmployeesBySalaryRange(
            @RequestParam Double min, @RequestParam Double max) {
        List<Employee> employees = employeeService.getEmployeesBySalaryRange(min, max);
        List<EmployeeDTO> dtoList = employeeService.convertToDTOList(employees);
        return new ResponseEntity<List<EmployeeDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}/level", method = RequestMethod.GET)
    public ResponseEntity<Map<String, String>> getEmployeeLevel(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        String level = employeeService.getEmployeeLevel(employee);
        Map<String, String> response = new HashMap<String, String>();
        response.put("employeeName", employeeService.formatEmployeeName(employee));
        response.put("level", level);
        return new ResponseEntity<Map<String, String>>(response, HttpStatus.OK);
    }

    @RequestMapping(value = "/search", method = RequestMethod.GET)
    public ResponseEntity<?> searchByEmail(@RequestParam String email,
                                           HttpServletRequest request) {
        Optional<Employee> employee = employeeService.findByEmail(email);
        if (employee.isPresent()) {
            EmployeeDTO dto = employeeService.convertToDTO(employee.get());
            return new ResponseEntity<EmployeeDTO>(dto, HttpStatus.OK);
        } else {
            Map<String, String> error = new HashMap<String, String>();
            error.put("message", "Employee not found with email: " + email);
            return new ResponseEntity<Map<String, String>>(error, HttpStatus.NOT_FOUND);
        }
    }
}
