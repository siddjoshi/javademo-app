package com.example.legacy.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimeOffRequestRepository extends JpaRepository<TimeOffRequest, Long> {

    List<TimeOffRequest> findByEmployeeName(String employeeName);

    List<TimeOffRequest> findByStatus(String status);

    List<TimeOffRequest> findByRequestType(String requestType);

    @Query("SELECT t FROM TimeOffRequest t WHERE t.employee.id = :employeeId ORDER BY t.createdDate DESC")
    List<TimeOffRequest> findByEmployeeId(@Param("employeeId") Long employeeId);

    @Query("SELECT t FROM TimeOffRequest t WHERE t.status = 'PENDING' ORDER BY t.createdDate ASC")
    List<TimeOffRequest> findPendingRequests();
}
