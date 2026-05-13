package com.example.legacy.service;

import com.example.legacy.dto.EmployeeDTO;
import com.example.legacy.model.Department;
import com.example.legacy.model.DepartmentRepository;
import com.example.legacy.model.Employee;
import com.example.legacy.model.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@Transactional
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Employee> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        // Legacy: sort using anonymous inner class instead of lambda
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.getLastName().compareTo(e2.getLastName());
            }
        });
        return employees;
    }

    public Employee getEmployeeById(Long id) {
        // Legacy: use .get() with isPresent() instead of orElseThrow with lambda
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isPresent()) {
            return optionalEmployee.get();
        } else {
            throw new EntityNotFoundException("Employee not found with id: " + id);
        }
    }

    public Employee createEmployee(Employee employee) {
        employee.setHireDate(new Date());
        employee.setLastModified(new Date());

        // Legacy: set department reference if departmentName is provided
        if (employee.getDepartmentName() != null && !employee.getDepartmentName().isEmpty()) {
            Optional<Department> dept = departmentRepository.findByName(employee.getDepartmentName());
            if (dept.isPresent()) {
                employee.setDepartment(dept.get());
            }
        }

        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = getEmployeeById(id);

        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setDepartmentName(employeeDetails.getDepartmentName());
        employee.setSalary(employeeDetails.getSalary());
        employee.setLastModified(new Date());

        // Legacy: set department reference
        if (employeeDetails.getDepartmentName() != null && !employeeDetails.getDepartmentName().isEmpty()) {
            Optional<Department> dept = departmentRepository.findByName(employeeDetails.getDepartmentName());
            if (dept.isPresent()) {
                employee.setDepartment(dept.get());
            }
        }

        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }

    /**
     * Legacy: uses traditional for-loop instead of streams
     */
    public List<Employee> getEmployeesBySalaryRange(Double minSalary, Double maxSalary) {
        List<Employee> allEmployees = employeeRepository.findAll();
        List<Employee> result = new ArrayList<Employee>();
        for (int i = 0; i < allEmployees.size(); i++) {
            Employee emp = allEmployees.get(i);
            if (emp.getSalary() != null) {
                // Legacy: unnecessary boxing/unboxing
                double salaryValue = Double.valueOf(emp.getSalary()).doubleValue();
                if (salaryValue >= minSalary.doubleValue() && salaryValue <= maxSalary.doubleValue()) {
                    result.add(emp);
                }
            }
        }
        return result;
    }

    /**
     * Legacy: String concatenation instead of StringBuilder or String.format
     */
    public String formatEmployeeName(Employee employee) {
        String fullName = "";
        fullName = fullName + employee.getFirstName();
        fullName = fullName + " ";
        fullName = fullName + employee.getLastName();
        fullName = fullName + " (" + employee.getEmail() + ")";
        return fullName;
    }

    /**
     * Legacy: old-style switch statement and manual date formatting
     */
    public String getEmployeeLevel(Employee employee) {
        String level;
        Double salary = employee.getSalary();
        if (salary == null) {
            salary = Double.valueOf(0.0);
        }
        // Legacy: unnecessary Integer conversion
        int salaryBracket = Integer.valueOf((int) (salary.doubleValue() / 25000)).intValue();

        switch (salaryBracket) {
            case 0:
                level = "Junior";
                break;
            case 1:
                level = "Mid-Level";
                break;
            case 2:
                level = "Senior";
                break;
            case 3:
                level = "Lead";
                break;
            default:
                level = "Executive";
                break;
        }
        return level;
    }

    public EmployeeDTO convertToDTO(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setDepartmentName(employee.getDepartmentName());
        dto.setSalary(employee.getSalary());
        if (employee.getHireDate() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            dto.setHireDate(sdf.format(employee.getHireDate()));
        }
        return dto;
    }

    public List<EmployeeDTO> convertToDTOList(List<Employee> employees) {
        // Legacy: manual iteration instead of stream().map().collect()
        List<EmployeeDTO> dtoList = new ArrayList<EmployeeDTO>();
        for (Employee employee : employees) {
            dtoList.add(convertToDTO(employee));
        }
        return dtoList;
    }

    public List<Employee> findByDepartment(String departmentName) {
        return employeeRepository.findByDepartmentName(departmentName);
    }

    public Optional<Employee> findByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }
}
