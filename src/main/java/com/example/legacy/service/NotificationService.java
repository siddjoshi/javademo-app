package com.example.legacy.service;

import com.example.legacy.dto.NotificationDTO;
import com.example.legacy.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@Transactional
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public Notification createNotification(Long employeeId, String title, String message,
                                            String notificationType) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(employeeId);
        if (!optionalEmployee.isPresent()) {
            throw new EntityNotFoundException("Employee not found with id: " + employeeId);
        }
        Employee employee = optionalEmployee.get();

        Notification notification = new Notification(
                employee.getFirstName() + " " + employee.getLastName(),
                title, message, notificationType
        );
        notification.setEmployee(employee);
        return notificationRepository.save(notification);
    }

    public List<Notification> getNotificationsByEmployee(Long employeeId) {
        return notificationRepository.findByEmployeeId(employeeId);
    }

    public List<Notification> getUnreadNotifications(Long employeeId) {
        return notificationRepository.findUnreadByEmployeeId(employeeId);
    }

    public Long getUnreadCount(Long employeeId) {
        return notificationRepository.countUnreadByEmployeeId(employeeId);
    }

    public Notification markAsRead(Long notificationId) {
        Optional<Notification> optional = notificationRepository.findById(notificationId);
        if (!optional.isPresent()) {
            throw new EntityNotFoundException("Notification not found with id: " + notificationId);
        }
        Notification notification = optional.get();
        notification.setIsRead(Boolean.TRUE);
        notification.setReadDate(new Date());
        return notificationRepository.save(notification);
    }

    public void markAllAsRead(Long employeeId) {
        List<Notification> unread = notificationRepository.findUnreadByEmployeeId(employeeId);
        for (Notification notification : unread) {
            notification.setIsRead(Boolean.TRUE);
            notification.setReadDate(new Date());
            notificationRepository.save(notification);
        }
    }

    public void deleteNotification(Long notificationId) {
        Optional<Notification> optional = notificationRepository.findById(notificationId);
        if (!optional.isPresent()) {
            throw new EntityNotFoundException("Notification not found with id: " + notificationId);
        }
        notificationRepository.delete(optional.get());
    }

    /**
     * Legacy: send system-wide notification to all employees using manual iteration
     */
    public List<Notification> broadcastNotification(String title, String message) {
        List<Employee> allEmployees = employeeRepository.findAll();
        List<Notification> notifications = new ArrayList<Notification>();
        for (int i = 0; i < allEmployees.size(); i++) {
            Employee emp = allEmployees.get(i);
            Notification notification = new Notification(
                    emp.getFirstName() + " " + emp.getLastName(),
                    title, message, Notification.TYPE_SYSTEM
            );
            notification.setEmployee(emp);
            notifications.add(notificationRepository.save(notification));
        }
        return notifications;
    }

    public NotificationDTO convertToDTO(Notification notification) {
        NotificationDTO dto = new NotificationDTO();
        dto.setId(notification.getId());
        if (notification.getEmployee() != null) {
            dto.setEmployeeId(notification.getEmployee().getId());
        }
        dto.setEmployeeName(notification.getEmployeeName());
        dto.setTitle(notification.getTitle());
        dto.setMessage(notification.getMessage());
        dto.setNotificationType(notification.getNotificationType());
        dto.setIsRead(notification.getIsRead());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (notification.getCreatedDate() != null) {
            dto.setCreatedDate(sdf.format(notification.getCreatedDate()));
        }

        return dto;
    }

    public List<NotificationDTO> convertToDTOList(List<Notification> notifications) {
        List<NotificationDTO> dtoList = new ArrayList<NotificationDTO>();
        for (Notification notification : notifications) {
            dtoList.add(convertToDTO(notification));
        }
        return dtoList;
    }
}
