package com.example.legacy.config;

import com.example.legacy.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Calendar;
import java.util.Date;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private ProjectTaskRepository projectTaskRepository;

    @Autowired
    private TimeOffRequestRepository timeOffRequestRepository;

    @Autowired
    private PerformanceReviewRepository performanceReviewRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only seed if no data exists (idempotent)
        if (departmentRepository.count() > 0) {
            return;
        }

        // Create departments
        Department engineering = new Department("Engineering", "Software Engineering Department", "Building A");
        Department marketing = new Department("Marketing", "Marketing and Communications", "Building B");
        Department hr = new Department("Human Resources", "HR Department", "Building C");
        Department finance = new Department("Finance", "Finance and Accounting", "Building D");
        Department operations = new Department("Operations", "Business Operations and Infrastructure", "Building E");
        Department sales = new Department("Sales", "Sales and Business Development", "Building B");

        departmentRepository.save(engineering);
        departmentRepository.save(marketing);
        departmentRepository.save(hr);
        departmentRepository.save(finance);
        departmentRepository.save(operations);
        departmentRepository.save(sales);

        // Create employees with legacy Date usage
        Employee emp1 = new Employee("John", "Doe", "john.doe@example.com", "Engineering", 85000.0);
        emp1.setDepartment(engineering);
        emp1.setHireDate(createDate(-730));
        emp1.setLastModified(new Date());

        Employee emp2 = new Employee("Jane", "Smith", "jane.smith@example.com", "Engineering", 92000.0);
        emp2.setDepartment(engineering);
        emp2.setHireDate(createDate(-1095));
        emp2.setLastModified(new Date());

        Employee emp3 = new Employee("Bob", "Johnson", "bob.johnson@example.com", "Marketing", 72000.0);
        emp3.setDepartment(marketing);
        emp3.setHireDate(createDate(-365));
        emp3.setLastModified(new Date());

        Employee emp4 = new Employee("Alice", "Williams", "alice.williams@example.com", "Human Resources", 68000.0);
        emp4.setDepartment(hr);
        emp4.setHireDate(createDate(-547));
        emp4.setLastModified(new Date());

        Employee emp5 = new Employee("Charlie", "Brown", "charlie.brown@example.com", "Finance", 95000.0);
        emp5.setDepartment(finance);
        emp5.setHireDate(createDate(-1460));
        emp5.setLastModified(new Date());

        Employee emp6 = new Employee("Diana", "Prince", "diana.prince@example.com", "Engineering", 110000.0);
        emp6.setDepartment(engineering);
        emp6.setHireDate(createDate(-2190));
        emp6.setLastModified(new Date());

        Employee emp7 = new Employee("Michael", "Chen", "michael.chen@example.com", "Engineering", 98000.0);
        emp7.setDepartment(engineering);
        emp7.setHireDate(createDate(-480));
        emp7.setLastModified(new Date());

        Employee emp8 = new Employee("Sarah", "Davis", "sarah.davis@example.com", "Marketing", 78000.0);
        emp8.setDepartment(marketing);
        emp8.setHireDate(createDate(-200));
        emp8.setLastModified(new Date());

        Employee emp9 = new Employee("Robert", "Wilson", "robert.wilson@example.com", "Finance", 105000.0);
        emp9.setDepartment(finance);
        emp9.setHireDate(createDate(-900));
        emp9.setLastModified(new Date());

        Employee emp10 = new Employee("Emily", "Taylor", "emily.taylor@example.com", "Operations", 82000.0);
        emp10.setDepartment(operations);
        emp10.setHireDate(createDate(-600));
        emp10.setLastModified(new Date());

        Employee emp11 = new Employee("David", "Martinez", "david.martinez@example.com", "Sales", 88000.0);
        emp11.setDepartment(sales);
        emp11.setHireDate(createDate(-400));
        emp11.setLastModified(new Date());

        Employee emp12 = new Employee("Lisa", "Anderson", "lisa.anderson@example.com", "Human Resources", 73000.0);
        emp12.setDepartment(hr);
        emp12.setHireDate(createDate(-300));
        emp12.setLastModified(new Date());

        Employee emp13 = new Employee("James", "Thomas", "james.thomas@example.com", "Operations", 91000.0);
        emp13.setDepartment(operations);
        emp13.setHireDate(createDate(-1200));
        emp13.setLastModified(new Date());

        Employee emp14 = new Employee("Jennifer", "Garcia", "jennifer.garcia@example.com", "Sales", 76000.0);
        emp14.setDepartment(sales);
        emp14.setHireDate(createDate(-150));
        emp14.setLastModified(new Date());

        Employee emp15 = new Employee("William", "Lee", "william.lee@example.com", "Engineering", 115000.0);
        emp15.setDepartment(engineering);
        emp15.setHireDate(createDate(-1825));
        emp15.setLastModified(new Date());

        employeeRepository.save(emp1);
        employeeRepository.save(emp2);
        employeeRepository.save(emp3);
        employeeRepository.save(emp4);
        employeeRepository.save(emp5);
        employeeRepository.save(emp6);
        employeeRepository.save(emp7);
        employeeRepository.save(emp8);
        employeeRepository.save(emp9);
        employeeRepository.save(emp10);
        employeeRepository.save(emp11);
        employeeRepository.save(emp12);
        employeeRepository.save(emp13);
        employeeRepository.save(emp14);
        employeeRepository.save(emp15);

        // --- Create Projects ---

        Project proj1 = new Project("Cloud Migration", "Migrate legacy systems to cloud infrastructure",
                Project.STATUS_ACTIVE, 500000.0, createDate(-90), createDate(180), "Engineering");
        proj1.setDepartment(engineering);
        proj1.setProjectManager(emp6);
        projectRepository.save(proj1);

        Project proj2 = new Project("Brand Refresh Campaign", "Complete brand identity overhaul",
                Project.STATUS_ACTIVE, 150000.0, createDate(-60), createDate(120), "Marketing");
        proj2.setDepartment(marketing);
        proj2.setProjectManager(emp3);
        projectRepository.save(proj2);

        Project proj3 = new Project("ERP System Upgrade", "Upgrade financial ERP to latest version",
                Project.STATUS_PLANNING, 350000.0, createDate(30), createDate(365), "Finance");
        proj3.setDepartment(finance);
        proj3.setProjectManager(emp5);
        projectRepository.save(proj3);

        Project proj4 = new Project("Employee Wellness Program", "Launch comprehensive wellness initiative",
                Project.STATUS_ACTIVE, 80000.0, createDate(-30), createDate(270), "Human Resources");
        proj4.setDepartment(hr);
        proj4.setProjectManager(emp4);
        projectRepository.save(proj4);

        Project proj5 = new Project("Data Center Consolidation", "Consolidate three data centers into one",
                Project.STATUS_ON_HOLD, 1200000.0, createDate(-180), createDate(365), "Operations");
        proj5.setDepartment(operations);
        proj5.setProjectManager(emp13);
        projectRepository.save(proj5);

        Project proj6 = new Project("Mobile App v2", "Redesign and rebuild mobile application",
                Project.STATUS_ACTIVE, 280000.0, createDate(-45), createDate(150), "Engineering");
        proj6.setDepartment(engineering);
        proj6.setProjectManager(emp2);
        projectRepository.save(proj6);

        Project proj7 = new Project("Q4 Sales Push", "End of year sales acceleration program",
                Project.STATUS_COMPLETED, 95000.0, createDate(-180), createDate(-30), "Sales");
        proj7.setDepartment(sales);
        proj7.setProjectManager(emp11);
        projectRepository.save(proj7);

        // --- Create Project Tasks ---

        ProjectTask task1 = new ProjectTask("Set up cloud accounts", "Create AWS/Azure accounts and configure IAM",
                ProjectTask.STATUS_DONE, ProjectTask.PRIORITY_HIGH, "John Doe", createDate(-60), 40.0);
        task1.setProject(proj1);
        task1.setAssignee(emp1);
        task1.setActualHours(38.0);
        projectTaskRepository.save(task1);

        ProjectTask task2 = new ProjectTask("Migrate database layer", "Move databases to cloud-managed services",
                ProjectTask.STATUS_IN_PROGRESS, ProjectTask.PRIORITY_CRITICAL, "Jane Smith", createDate(30), 120.0);
        task2.setProject(proj1);
        task2.setAssignee(emp2);
        task2.setActualHours(65.0);
        projectTaskRepository.save(task2);

        ProjectTask task3 = new ProjectTask("Containerize services", "Docker containerization of microservices",
                ProjectTask.STATUS_TODO, ProjectTask.PRIORITY_HIGH, "Michael Chen", createDate(60), 80.0);
        task3.setProject(proj1);
        task3.setAssignee(emp7);
        projectTaskRepository.save(task3);

        ProjectTask task4 = new ProjectTask("CI/CD Pipeline setup", "Configure automated deployment pipelines",
                ProjectTask.STATUS_TODO, ProjectTask.PRIORITY_MEDIUM, "Diana Prince", createDate(90), 60.0);
        task4.setProject(proj1);
        task4.setAssignee(emp6);
        projectTaskRepository.save(task4);

        ProjectTask task5 = new ProjectTask("Load testing", "Performance and load testing in cloud environment",
                ProjectTask.STATUS_TODO, ProjectTask.PRIORITY_MEDIUM, "William Lee", createDate(120), 40.0);
        task5.setProject(proj1);
        task5.setAssignee(emp15);
        projectTaskRepository.save(task5);

        ProjectTask task6 = new ProjectTask("Design new logo", "Create updated brand logo variations",
                ProjectTask.STATUS_DONE, ProjectTask.PRIORITY_HIGH, "Bob Johnson", createDate(-30), 30.0);
        task6.setProject(proj2);
        task6.setAssignee(emp3);
        task6.setActualHours(28.0);
        projectTaskRepository.save(task6);

        ProjectTask task7 = new ProjectTask("Update website branding", "Apply new brand to corporate website",
                ProjectTask.STATUS_IN_PROGRESS, ProjectTask.PRIORITY_HIGH, "Sarah Davis", createDate(30), 50.0);
        task7.setProject(proj2);
        task7.setAssignee(emp8);
        task7.setActualHours(20.0);
        projectTaskRepository.save(task7);

        ProjectTask task8 = new ProjectTask("Design API screens", "Mobile app API integration screens",
                ProjectTask.STATUS_IN_PROGRESS, ProjectTask.PRIORITY_HIGH, "Jane Smith", createDate(30), 60.0);
        task8.setProject(proj6);
        task8.setAssignee(emp2);
        task8.setActualHours(25.0);
        projectTaskRepository.save(task8);

        ProjectTask task9 = new ProjectTask("Implement push notifications", "Add push notification support",
                ProjectTask.STATUS_TODO, ProjectTask.PRIORITY_MEDIUM, "John Doe", createDate(60), 40.0);
        task9.setProject(proj6);
        task9.setAssignee(emp1);
        projectTaskRepository.save(task9);

        ProjectTask task10 = new ProjectTask("Wellness portal setup", "Set up online wellness portal",
                ProjectTask.STATUS_IN_REVIEW, ProjectTask.PRIORITY_MEDIUM, "Alice Williams", createDate(15), 35.0);
        task10.setProject(proj4);
        task10.setAssignee(emp4);
        task10.setActualHours(32.0);
        projectTaskRepository.save(task10);

        // --- Create Time Off Requests ---

        TimeOffRequest tor1 = new TimeOffRequest("John Doe", TimeOffRequest.TYPE_VACATION,
                createDate(14), createDate(21), 5, "Family vacation to Hawaii");
        tor1.setEmployee(emp1);
        tor1.setStatus(TimeOffRequest.STATUS_PENDING);
        timeOffRequestRepository.save(tor1);

        TimeOffRequest tor2 = new TimeOffRequest("Jane Smith", TimeOffRequest.TYPE_SICK,
                createDate(-3), createDate(-2), 2, "Doctor appointment and recovery");
        tor2.setEmployee(emp2);
        tor2.setStatus(TimeOffRequest.STATUS_APPROVED);
        tor2.setReviewedBy("Diana Prince");
        tor2.setReviewedDate(createDate(-4));
        timeOffRequestRepository.save(tor2);

        TimeOffRequest tor3 = new TimeOffRequest("Bob Johnson", TimeOffRequest.TYPE_PERSONAL,
                createDate(7), createDate(9), 3, "Moving to new apartment");
        tor3.setEmployee(emp3);
        tor3.setStatus(TimeOffRequest.STATUS_PENDING);
        timeOffRequestRepository.save(tor3);

        TimeOffRequest tor4 = new TimeOffRequest("Michael Chen", TimeOffRequest.TYPE_VACATION,
                createDate(30), createDate(44), 10, "Trip to Japan");
        tor4.setEmployee(emp7);
        tor4.setStatus(TimeOffRequest.STATUS_APPROVED);
        tor4.setReviewedBy("Diana Prince");
        tor4.setReviewedDate(createDate(-1));
        timeOffRequestRepository.save(tor4);

        TimeOffRequest tor5 = new TimeOffRequest("Emily Taylor", TimeOffRequest.TYPE_PARENTAL,
                createDate(60), createDate(120), 42, "Maternity leave");
        tor5.setEmployee(emp10);
        tor5.setStatus(TimeOffRequest.STATUS_APPROVED);
        tor5.setReviewedBy("James Thomas");
        tor5.setReviewedDate(createDate(-10));
        timeOffRequestRepository.save(tor5);

        TimeOffRequest tor6 = new TimeOffRequest("David Martinez", TimeOffRequest.TYPE_VACATION,
                createDate(5), createDate(7), 3, "Long weekend getaway");
        tor6.setEmployee(emp11);
        tor6.setStatus(TimeOffRequest.STATUS_PENDING);
        timeOffRequestRepository.save(tor6);

        // --- Create Performance Reviews ---

        PerformanceReview pr1 = new PerformanceReview("John Doe", "Diana Prince", "2025-H1",
                4, "Strong technical skills, good team player",
                "Could improve documentation practices",
                "Lead a major project initiative, mentor junior developers");
        pr1.setEmployee(emp1);
        pr1.setStatus(PerformanceReview.STATUS_ACKNOWLEDGED);
        pr1.setSubmittedDate(createDate(-30));
        pr1.setAcknowledgedDate(createDate(-25));
        pr1.setEmployeeComments("Agree with the assessment. Will focus on documentation.");
        performanceReviewRepository.save(pr1);

        PerformanceReview pr2 = new PerformanceReview("Jane Smith", "Diana Prince", "2025-H1",
                5, "Exceptional problem-solving, drives innovation",
                "Could delegate more effectively",
                "Take on architect role, present at company tech talks");
        pr2.setEmployee(emp2);
        pr2.setStatus(PerformanceReview.STATUS_SUBMITTED);
        pr2.setSubmittedDate(createDate(-15));
        performanceReviewRepository.save(pr2);

        PerformanceReview pr3 = new PerformanceReview("Bob Johnson", "Sarah Davis", "2025-H1",
                3, "Creative campaign ideas, strong brand sense",
                "Needs to improve data-driven decision making",
                "Complete marketing analytics certification");
        pr3.setEmployee(emp3);
        pr3.setStatus(PerformanceReview.STATUS_SUBMITTED);
        pr3.setSubmittedDate(createDate(-10));
        performanceReviewRepository.save(pr3);

        PerformanceReview pr4 = new PerformanceReview("Charlie Brown", "Robert Wilson", "2025-H1",
                4, "Excellent attention to detail, regulatory compliance expertise",
                "Could improve cross-team collaboration",
                "Streamline quarterly reporting process");
        pr4.setEmployee(emp5);
        pr4.setStatus(PerformanceReview.STATUS_ACKNOWLEDGED);
        pr4.setSubmittedDate(createDate(-20));
        pr4.setAcknowledgedDate(createDate(-18));
        performanceReviewRepository.save(pr4);

        PerformanceReview pr5 = new PerformanceReview("Michael Chen", "Diana Prince", "2025-H1",
                4, "Quick learner, excellent code quality",
                "Should take more ownership of project planning",
                "Lead the mobile app v2 backend implementation");
        pr5.setEmployee(emp7);
        pr5.setStatus(PerformanceReview.STATUS_DRAFT);
        performanceReviewRepository.save(pr5);

        PerformanceReview pr6 = new PerformanceReview("Emily Taylor", "James Thomas", "2025-H1",
                4, "Excellent operational efficiency, strong vendor management",
                "Could improve technical depth",
                "Achieve AWS Solutions Architect certification");
        pr6.setEmployee(emp10);
        pr6.setStatus(PerformanceReview.STATUS_SUBMITTED);
        pr6.setSubmittedDate(createDate(-5));
        performanceReviewRepository.save(pr6);

        // --- Create Notifications ---

        Notification n1 = new Notification("John Doe", "Time Off Request Submitted",
                "Your VACATION request for 5 days has been submitted.", Notification.TYPE_INFO);
        n1.setEmployee(emp1);
        notificationRepository.save(n1);

        Notification n2 = new Notification("Jane Smith", "Performance Review Available",
                "Your performance review for 2025-H1 is ready. Please review and acknowledge.",
                Notification.TYPE_ACTION_REQUIRED);
        n2.setEmployee(emp2);
        notificationRepository.save(n2);

        Notification n3 = new Notification("Diana Prince", "New Time Off Request to Review",
                "John Doe has submitted a vacation request for 5 days.",
                Notification.TYPE_APPROVAL);
        n3.setEmployee(emp6);
        notificationRepository.save(n3);

        Notification n4 = new Notification("Michael Chen", "Time Off Request Approved",
                "Your vacation request for 10 days has been approved.",
                Notification.TYPE_INFO);
        n4.setEmployee(emp7);
        n4.setIsRead(Boolean.TRUE);
        n4.setReadDate(createDate(-1));
        notificationRepository.save(n4);

        Notification n5 = new Notification("Bob Johnson", "Project Task Assigned",
                "You have been assigned to 'Update website branding' in the Brand Refresh Campaign.",
                Notification.TYPE_INFO);
        n5.setEmployee(emp3);
        notificationRepository.save(n5);

        // --- Create Audit Logs ---

        AuditLog al1 = new AuditLog("Employee", emp1.getId(), AuditLog.ACTION_CREATE,
                "SYSTEM", "Employee John Doe created via data initializer");
        al1.setTimestamp(createDate(-730));
        auditLogRepository.save(al1);

        AuditLog al2 = new AuditLog("Project", proj1.getId(), AuditLog.ACTION_CREATE,
                "admin", "Project 'Cloud Migration' created");
        al2.setTimestamp(createDate(-90));
        auditLogRepository.save(al2);

        AuditLog al3 = new AuditLog("TimeOffRequest", tor2.getId(), AuditLog.ACTION_UPDATE,
                "Diana Prince", "Time off request approved for Jane Smith");
        al3.setChangedFields("status");
        al3.setOldValues("PENDING");
        al3.setNewValues("APPROVED");
        al3.setTimestamp(createDate(-4));
        auditLogRepository.save(al3);

        AuditLog al4 = new AuditLog("PerformanceReview", pr1.getId(), AuditLog.ACTION_UPDATE,
                "John Doe", "Performance review acknowledged");
        al4.setChangedFields("status");
        al4.setOldValues("SUBMITTED");
        al4.setNewValues("ACKNOWLEDGED");
        al4.setTimestamp(createDate(-25));
        auditLogRepository.save(al4);

        AuditLog al5 = new AuditLog("ProjectTask", task1.getId(), AuditLog.ACTION_UPDATE,
                "John Doe", "Task 'Set up cloud accounts' marked as DONE");
        al5.setChangedFields("status");
        al5.setOldValues("IN_PROGRESS");
        al5.setNewValues("DONE");
        al5.setTimestamp(createDate(-30));
        auditLogRepository.save(al5);

        System.out.println("=== Data Initialization Complete ===");
        System.out.println("Departments: " + departmentRepository.count());
        System.out.println("Employees: " + employeeRepository.count());
        System.out.println("Projects: " + projectRepository.count());
        System.out.println("Project Tasks: " + projectTaskRepository.count());
        System.out.println("Time Off Requests: " + timeOffRequestRepository.count());
        System.out.println("Performance Reviews: " + performanceReviewRepository.count());
        System.out.println("Notifications: " + notificationRepository.count());
        System.out.println("Audit Logs: " + auditLogRepository.count());
    }

    /**
     * Legacy: create a Date offset from today by the given number of days
     */
    private Date createDate(int daysOffset) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, daysOffset);
        return cal.getTime();
    }
}
