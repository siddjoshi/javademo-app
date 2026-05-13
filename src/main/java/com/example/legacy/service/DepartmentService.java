package com.example.legacy.service;

import com.example.legacy.model.Department;
import com.example.legacy.model.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.util.*;

@Service
@Transactional
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAllDepartments() {
        List<Department> departments = departmentRepository.findAll();
        // Legacy: sort using anonymous inner class instead of lambda
        Collections.sort(departments, new Comparator<Department>() {
            @Override
            public int compare(Department d1, Department d2) {
                return d1.getName().compareTo(d2.getName());
            }
        });
        return departments;
    }

    public Department getDepartmentById(Long id) {
        // Legacy: use .get() with isPresent() instead of orElseThrow
        Optional<Department> optionalDepartment = departmentRepository.findById(id);
        if (optionalDepartment.isPresent()) {
            return optionalDepartment.get();
        } else {
            throw new EntityNotFoundException("Department not found with id: " + id);
        }
    }

    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, Department departmentDetails) {
        Department department = getDepartmentById(id);
        department.setName(departmentDetails.getName());
        department.setDescription(departmentDetails.getDescription());
        department.setLocation(departmentDetails.getLocation());
        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {
        Department department = getDepartmentById(id);
        departmentRepository.delete(department);
    }

    public Department findByName(String name) {
        // Legacy: verbose Optional handling
        Optional<Department> optionalDepartment = departmentRepository.findByName(name);
        if (optionalDepartment.isPresent()) {
            return optionalDepartment.get();
        }
        return null;
    }

    /**
     * Legacy: String concatenation for building summary
     */
    public String getDepartmentSummary(Department department) {
        String summary = "";
        summary = summary + "Department: " + department.getName();
        summary = summary + "\n";
        summary = summary + "Location: " + department.getLocation();
        summary = summary + "\n";
        summary = summary + "Description: " + department.getDescription();
        return summary;
    }
}
