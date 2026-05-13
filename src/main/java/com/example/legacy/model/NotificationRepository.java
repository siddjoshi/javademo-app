package com.example.legacy.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByEmployeeName(String employeeName);

    @Query("SELECT n FROM Notification n WHERE n.employee.id = :employeeId ORDER BY n.createdDate DESC")
    List<Notification> findByEmployeeId(@Param("employeeId") Long employeeId);

    @Query("SELECT n FROM Notification n WHERE n.employee.id = :employeeId AND n.isRead = false ORDER BY n.createdDate DESC")
    List<Notification> findUnreadByEmployeeId(@Param("employeeId") Long employeeId);

    @Query("SELECT COUNT(n) FROM Notification n WHERE n.employee.id = :employeeId AND n.isRead = false")
    Long countUnreadByEmployeeId(@Param("employeeId") Long employeeId);
}
