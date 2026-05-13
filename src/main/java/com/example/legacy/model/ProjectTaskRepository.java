package com.example.legacy.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectTaskRepository extends JpaRepository<ProjectTask, Long> {

    List<ProjectTask> findByProjectId(Long projectId);

    List<ProjectTask> findByStatus(String status);

    List<ProjectTask> findByAssigneeName(String assigneeName);

    @Query("SELECT t FROM ProjectTask t WHERE t.project.id = :projectId AND t.status = :status")
    List<ProjectTask> findByProjectIdAndStatus(@Param("projectId") Long projectId,
                                                @Param("status") String status);

    @Query("SELECT t FROM ProjectTask t WHERE t.priority = :priority AND t.status != 'DONE'")
    List<ProjectTask> findOpenTasksByPriority(@Param("priority") String priority);
}
