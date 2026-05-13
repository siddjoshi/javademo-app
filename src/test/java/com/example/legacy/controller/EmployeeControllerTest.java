package com.example.legacy.controller;

import com.example.legacy.model.Employee;
import com.example.legacy.model.EmployeeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetAllEmployees() throws Exception {
        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    public void testGetEmployeeById() throws Exception {
        // DataInitializer seeds employee with id=1
        Employee employee = employeeRepository.findAll().get(0);

        mockMvc.perform(get("/api/employees/" + employee.getId()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(employee.getId()));
    }

    @Test
    public void testCreateEmployee() throws Exception {
        Employee newEmployee = new Employee("New", "Employee", "new.employee@example.com", "Engineering", 65000.0);

        mockMvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newEmployee)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("New"))
                .andExpect(jsonPath("$.lastName").value("Employee"))
                .andExpect(jsonPath("$.email").value("new.employee@example.com"));
    }

    @Test
    public void testGetEmployeeByIdNotFound() throws Exception {
        mockMvc.perform(get("/api/employees/99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testGetEmployeesBySalaryRange() throws Exception {
        mockMvc.perform(get("/api/employees/salary-range")
                .param("min", "60000")
                .param("max", "100000"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    public void testGetEmployeeLevel() throws Exception {
        Employee employee = employeeRepository.findAll().get(0);

        mockMvc.perform(get("/api/employees/" + employee.getId() + "/level"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.level").isNotEmpty())
                .andExpect(jsonPath("$.employeeName").isNotEmpty());
    }

    @Test
    public void testSearchByEmail() throws Exception {
        mockMvc.perform(get("/api/employees/search")
                .param("email", "john.doe@example.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("john.doe@example.com"));
    }

    @Test
    public void testSearchByEmailNotFound() throws Exception {
        mockMvc.perform(get("/api/employees/search")
                .param("email", "nonexistent@example.com"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testDeleteEmployee() throws Exception {
        Employee employee = new Employee("ToDelete", "User", "todelete@example.com", "Marketing", 50000.0);
        Employee saved = employeeRepository.save(employee);

        mockMvc.perform(delete("/api/employees/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deleted").value(true));
    }
}
