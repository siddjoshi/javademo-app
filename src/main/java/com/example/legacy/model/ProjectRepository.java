package com.example.legacy.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByStatus(String status);

    List<Project> findByDepartmentName(String departmentName);

    @Query("SELECT p FROM Project p WHERE p.budget > :minBudget")
    List<Project> findByBudgetGreaterThan(@Param("minBudget") Double minBudget);

    @Query("SELECT p FROM Project p WHERE p.status = :status AND p.departmentName = :departmentName")
    List<Project> findByStatusAndDepartment(@Param("status") String status,
                                             @Param("departmentName") String departmentName);
}
