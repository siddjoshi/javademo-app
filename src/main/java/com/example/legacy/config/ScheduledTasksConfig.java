package com.example.legacy.config;

import com.example.legacy.model.*;
import com.example.legacy.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Component
@EnableScheduling
public class ScheduledTasksConfig {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private TimeOffRequestRepository timeOffRequestRepository;

    @Autowired
    private AuditLogService auditLogService;

    /**
     * Legacy: Run daily report generation (every 24 hours for demo, configurable)
     * In a real app this would run at a specific time.
     */
    @Scheduled(fixedDelayString = "${app.scheduling.daily-report-interval:86400000}")
    public void generateDailyReport() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String timestamp = sdf.format(new Date());

        long employeeCount = employeeRepository.count();
        long projectCount = projectRepository.count();

        // Legacy: string concatenation for building report
        String report = "";
        report = report + "=== Daily Report ===";
        report = report + "\n";
        report = report + "Generated at: " + timestamp;
        report = report + "\n";
        report = report + "Total Employees: " + employeeCount;
        report = report + "\n";
        report = report + "Total Projects: " + projectCount;
        report = report + "\n";

        // Count pending time-off requests
        List<TimeOffRequest> pendingRequests = timeOffRequestRepository.findByStatus(
                TimeOffRequest.STATUS_PENDING);
        report = report + "Pending Time-Off Requests: " + pendingRequests.size();
        report = report + "\n";

        // Count active projects
        List<Project> activeProjects = projectRepository.findByStatus(Project.STATUS_ACTIVE);
        report = report + "Active Projects: " + activeProjects.size();

        System.out.println(report);

        // Log the report generation
        auditLogService.logAction("System", Long.valueOf(0), "REPORT",
                "SYSTEM", "Daily report generated at " + timestamp);
    }

    /**
     * Legacy: Check for overdue project tasks (every 6 hours for demo)
     */
    @Scheduled(fixedDelayString = "${app.scheduling.overdue-check-interval:21600000}")
    public void checkOverdueTasks() {
        System.out.println("[" + new Date() + "] Running overdue task check...");
        // In a real application, this would check for overdue tasks and send notifications
    }
}
