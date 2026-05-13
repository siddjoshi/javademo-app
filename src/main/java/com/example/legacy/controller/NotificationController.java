package com.example.legacy.controller;

import com.example.legacy.dto.NotificationDTO;
import com.example.legacy.model.Notification;
import com.example.legacy.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @RequestMapping(value = "/employee/{employeeId}", method = RequestMethod.GET)
    public ResponseEntity<List<NotificationDTO>> getNotifications(@PathVariable Long employeeId) {
        List<Notification> notifications = notificationService.getNotificationsByEmployee(employeeId);
        List<NotificationDTO> dtoList = notificationService.convertToDTOList(notifications);
        return new ResponseEntity<List<NotificationDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/employee/{employeeId}/unread", method = RequestMethod.GET)
    public ResponseEntity<List<NotificationDTO>> getUnreadNotifications(@PathVariable Long employeeId) {
        List<Notification> notifications = notificationService.getUnreadNotifications(employeeId);
        List<NotificationDTO> dtoList = notificationService.convertToDTOList(notifications);
        return new ResponseEntity<List<NotificationDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/employee/{employeeId}/unread-count", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Object>> getUnreadCount(@PathVariable Long employeeId) {
        Long count = notificationService.getUnreadCount(employeeId);
        Map<String, Object> response = new HashMap<String, Object>();
        response.put("employeeId", employeeId);
        response.put("unreadCount", count);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}/read", method = RequestMethod.PUT)
    public ResponseEntity<NotificationDTO> markAsRead(@PathVariable Long id) {
        Notification notification = notificationService.markAsRead(id);
        NotificationDTO dto = notificationService.convertToDTO(notification);
        return new ResponseEntity<NotificationDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/employee/{employeeId}/read-all", method = RequestMethod.PUT)
    public ResponseEntity<Map<String, Boolean>> markAllAsRead(@PathVariable Long employeeId) {
        notificationService.markAllAsRead(employeeId);
        Map<String, Boolean> response = new HashMap<String, Boolean>();
        response.put("success", Boolean.TRUE);
        return new ResponseEntity<Map<String, Boolean>>(response, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Map<String, Boolean>> deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        Map<String, Boolean> response = new HashMap<String, Boolean>();
        response.put("deleted", Boolean.TRUE);
        return new ResponseEntity<Map<String, Boolean>>(response, HttpStatus.OK);
    }

    @RequestMapping(value = "/broadcast", method = RequestMethod.POST)
    public ResponseEntity<Map<String, Object>> broadcastNotification(
            @RequestParam String title,
            @RequestParam String message) {
        List<Notification> notifications = notificationService.broadcastNotification(title, message);
        Map<String, Object> response = new HashMap<String, Object>();
        response.put("success", Boolean.TRUE);
        response.put("recipientCount", Integer.valueOf(notifications.size()));
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
