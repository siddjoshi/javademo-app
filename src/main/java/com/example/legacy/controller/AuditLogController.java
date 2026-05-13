package com.example.legacy.controller;

import com.example.legacy.model.AuditLog;
import com.example.legacy.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/audit")
public class AuditLogController {

    @Autowired
    private AuditLogService auditLogService;

    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<AuditLog>> getAllAuditLogs() {
        List<AuditLog> logs = auditLogService.getAllAuditLogs();
        return new ResponseEntity<List<AuditLog>>(logs, HttpStatus.OK);
    }

    @RequestMapping(value = "/entity/{entityType}/{entityId}", method = RequestMethod.GET)
    public ResponseEntity<List<AuditLog>> getAuditLogsByEntity(
            @PathVariable String entityType, @PathVariable Long entityId) {
        List<AuditLog> logs = auditLogService.getAuditLogsByEntity(entityType, entityId);
        return new ResponseEntity<List<AuditLog>>(logs, HttpStatus.OK);
    }

    @RequestMapping(value = "/user/{performedBy}", method = RequestMethod.GET)
    public ResponseEntity<List<AuditLog>> getAuditLogsByUser(@PathVariable String performedBy) {
        List<AuditLog> logs = auditLogService.getAuditLogsByUser(performedBy);
        return new ResponseEntity<List<AuditLog>>(logs, HttpStatus.OK);
    }

    @RequestMapping(value = "/action/{action}", method = RequestMethod.GET)
    public ResponseEntity<List<AuditLog>> getAuditLogsByAction(@PathVariable String action) {
        List<AuditLog> logs = auditLogService.getAuditLogsByAction(action);
        return new ResponseEntity<List<AuditLog>>(logs, HttpStatus.OK);
    }

    @RequestMapping(value = "/summary", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Integer>> getActionSummary() {
        Map<String, Integer> summary = auditLogService.getActionSummary();
        return new ResponseEntity<Map<String, Integer>>(summary, HttpStatus.OK);
    }
}
