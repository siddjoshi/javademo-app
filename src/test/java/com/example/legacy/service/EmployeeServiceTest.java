package com.example.legacy.service;

import com.example.legacy.dto.EmployeeDTO;
import com.example.legacy.model.Employee;
import com.example.legacy.model.EmployeeRepository;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class EmployeeServiceTest {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    public void testGetAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        assertNotNull(employees);
        // DataInitializer seeds 6 employees
        assertTrue("Should have seeded employees", employees.size() >= 1);
    }

    @Test
    public void testCreateAndGetEmployee() {
        Employee employee = new Employee("Test", "User", "test.user@example.com", "Engineering", 75000.0);
        Employee saved = employeeService.createEmployee(employee);

        assertNotNull(saved.getId());
        assertEquals("Test", saved.getFirstName());
        assertEquals("User", saved.getLastName());
        assertEquals("test.user@example.com", saved.getEmail());

        Employee retrieved = employeeService.getEmployeeById(saved.getId());
        assertEquals(saved.getId(), retrieved.getId());
    }

    @Test
    public void testUpdateEmployee() {
        Employee employee = new Employee("Update", "Test", "update.test@example.com", "Marketing", 60000.0);
        Employee saved = employeeService.createEmployee(employee);

        saved.setFirstName("Updated");
        saved.setSalary(70000.0);
        Employee updated = employeeService.updateEmployee(saved.getId(), saved);

        assertEquals("Updated", updated.getFirstName());
        assertEquals(Double.valueOf(70000.0), updated.getSalary());
    }

    @Test(expected = EntityNotFoundException.class)
    public void testGetEmployeeByIdNotFound() {
        employeeService.getEmployeeById(99999L);
    }

    @Test
    public void testGetEmployeesBySalaryRange() {
        List<Employee> employees = employeeService.getEmployeesBySalaryRange(70000.0, 100000.0);
        assertNotNull(employees);
        for (Employee emp : employees) {
            assertTrue(emp.getSalary() >= 70000.0);
            assertTrue(emp.getSalary() <= 100000.0);
        }
    }

    @Test
    public void testFormatEmployeeName() {
        Employee employee = new Employee("John", "Doe", "john@test.com", "Engineering", 50000.0);
        String formatted = employeeService.formatEmployeeName(employee);
        assertEquals("John Doe (john@test.com)", formatted);
    }

    @Test
    public void testGetEmployeeLevel() {
        Employee junior = new Employee("A", "B", "a@test.com", "Eng", 20000.0);
        assertEquals("Junior", employeeService.getEmployeeLevel(junior));

        Employee mid = new Employee("C", "D", "c@test.com", "Eng", 30000.0);
        assertEquals("Mid-Level", employeeService.getEmployeeLevel(mid));

        Employee senior = new Employee("E", "F", "e@test.com", "Eng", 55000.0);
        assertEquals("Senior", employeeService.getEmployeeLevel(senior));

        Employee lead = new Employee("G", "H", "g@test.com", "Eng", 80000.0);
        assertEquals("Lead", employeeService.getEmployeeLevel(lead));

        Employee exec = new Employee("I", "J", "i@test.com", "Eng", 120000.0);
        assertEquals("Executive", employeeService.getEmployeeLevel(exec));
    }

    @Test
    public void testConvertToDTO() {
        Employee employee = new Employee("DTO", "Test", "dto.test@example.com", "Finance", 80000.0);
        Employee saved = employeeService.createEmployee(employee);

        EmployeeDTO dto = employeeService.convertToDTO(saved);
        assertEquals(saved.getId(), dto.getId());
        assertEquals("DTO", dto.getFirstName());
        assertEquals("Test", dto.getLastName());
        assertEquals("dto.test@example.com", dto.getEmail());
        assertEquals(Double.valueOf(80000.0), dto.getSalary());
        assertNotNull(dto.getHireDate());
    }

    @Test
    public void testDeleteEmployee() {
        Employee employee = new Employee("Delete", "Me", "delete.me@example.com", "HR", 50000.0);
        Employee saved = employeeService.createEmployee(employee);
        Long id = saved.getId();

        employeeService.deleteEmployee(id);

        try {
            employeeService.getEmployeeById(id);
            fail("Should have thrown EntityNotFoundException");
        } catch (EntityNotFoundException e) {
            // expected
        }
    }
}
