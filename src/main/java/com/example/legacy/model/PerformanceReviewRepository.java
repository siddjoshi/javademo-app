package com.example.legacy.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PerformanceReviewRepository extends JpaRepository<PerformanceReview, Long> {

    List<PerformanceReview> findByEmployeeName(String employeeName);

    List<PerformanceReview> findByReviewerName(String reviewerName);

    List<PerformanceReview> findByReviewPeriod(String reviewPeriod);

    List<PerformanceReview> findByStatus(String status);

    @Query("SELECT p FROM PerformanceReview p WHERE p.employee.id = :employeeId ORDER BY p.createdDate DESC")
    List<PerformanceReview> findByEmployeeId(@Param("employeeId") Long employeeId);

    @Query("SELECT AVG(p.rating) FROM PerformanceReview p WHERE p.reviewPeriod = :period")
    Double findAverageRatingByPeriod(@Param("period") String period);
}
