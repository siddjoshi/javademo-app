package com.example.legacy.service;

import com.example.legacy.model.AuditLog;
import com.example.legacy.model.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    public AuditLog logAction(String entityType, Long entityId, String action,
                               String performedBy, String description) {
        AuditLog auditLog = new AuditLog(entityType, entityId, action, performedBy, description);
        return auditLogRepository.save(auditLog);
    }

    public AuditLog logActionWithDetails(String entityType, Long entityId, String action,
                                          String performedBy, String description,
                                          String changedFields, String oldValues,
                                          String newValues) {
        AuditLog auditLog = new AuditLog(entityType, entityId, action, performedBy, description);
        auditLog.setChangedFields(changedFields);
        auditLog.setOldValues(oldValues);
        auditLog.setNewValues(newValues);
        return auditLogRepository.save(auditLog);
    }

    public List<AuditLog> getAllAuditLogs() {
        return auditLogRepository.findAllOrderByTimestampDesc();
    }

    public List<AuditLog> getAuditLogsByEntity(String entityType, Long entityId) {
        return auditLogRepository.findByEntityTypeAndEntityId(entityType, entityId);
    }

    public List<AuditLog> getAuditLogsByUser(String performedBy) {
        return auditLogRepository.findByPerformedBy(performedBy);
    }

    public List<AuditLog> getAuditLogsByAction(String action) {
        return auditLogRepository.findByAction(action);
    }

    public List<AuditLog> getAuditLogsByDateRange(Date start, Date end) {
        return auditLogRepository.findByDateRange(start, end);
    }

    /**
     * Legacy: build audit summary using string concatenation and manual iteration
     */
    public Map<String, Integer> getActionSummary() {
        List<AuditLog> allLogs = auditLogRepository.findAll();
        Map<String, Integer> summary = new HashMap<String, Integer>();

        for (int i = 0; i < allLogs.size(); i++) {
            AuditLog log = allLogs.get(i);
            String action = log.getAction();
            if (summary.containsKey(action)) {
                Integer currentCount = summary.get(action);
                summary.put(action, Integer.valueOf(currentCount.intValue() + 1));
            } else {
                summary.put(action, Integer.valueOf(1));
            }
        }

        return summary;
    }

    /**
     * Legacy: format audit log entry using string concatenation
     */
    public String formatAuditEntry(AuditLog log) {
        String entry = "";
        entry = entry + "[" + log.getTimestamp() + "] ";
        entry = entry + log.getAction() + " ";
        entry = entry + log.getEntityType() + " #" + log.getEntityId();
        entry = entry + " by " + log.getPerformedBy();
        if (log.getDescription() != null && !log.getDescription().isEmpty()) {
            entry = entry + " - " + log.getDescription();
        }
        return entry;
    }
}
