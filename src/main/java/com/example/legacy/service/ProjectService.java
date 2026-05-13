package com.example.legacy.service;

import com.example.legacy.dto.ProjectDTO;
import com.example.legacy.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@Transactional
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private ProjectTaskRepository projectTaskRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Project> getAllProjects() {
        List<Project> projects = projectRepository.findAll();
        Collections.sort(projects, new Comparator<Project>() {
            @Override
            public int compare(Project p1, Project p2) {
                return p1.getName().compareTo(p2.getName());
            }
        });
        return projects;
    }

    public Project getProjectById(Long id) {
        Optional<Project> optionalProject = projectRepository.findById(id);
        if (optionalProject.isPresent()) {
            return optionalProject.get();
        } else {
            throw new EntityNotFoundException("Project not found with id: " + id);
        }
    }

    public Project createProject(Project project) {
        project.setCreatedDate(new Date());
        project.setLastModified(new Date());
        if (project.getStatus() == null || project.getStatus().isEmpty()) {
            project.setStatus(Project.STATUS_PLANNING);
        }

        if (project.getDepartmentName() != null && !project.getDepartmentName().isEmpty()) {
            Optional<Department> dept = departmentRepository.findByName(project.getDepartmentName());
            if (dept.isPresent()) {
                project.setDepartment(dept.get());
            }
        }

        return projectRepository.save(project);
    }

    public Project updateProject(Long id, Project projectDetails) {
        Project project = getProjectById(id);
        project.setName(projectDetails.getName());
        project.setDescription(projectDetails.getDescription());
        project.setStatus(projectDetails.getStatus());
        project.setBudget(projectDetails.getBudget());
        project.setStartDate(projectDetails.getStartDate());
        project.setEndDate(projectDetails.getEndDate());
        project.setDepartmentName(projectDetails.getDepartmentName());
        project.setLastModified(new Date());

        if (projectDetails.getDepartmentName() != null && !projectDetails.getDepartmentName().isEmpty()) {
            Optional<Department> dept = departmentRepository.findByName(projectDetails.getDepartmentName());
            if (dept.isPresent()) {
                project.setDepartment(dept.get());
            }
        }

        return projectRepository.save(project);
    }

    public void deleteProject(Long id) {
        Project project = getProjectById(id);
        projectRepository.delete(project);
    }

    public List<Project> getProjectsByStatus(String status) {
        return projectRepository.findByStatus(status);
    }

    public List<Project> getProjectsByDepartment(String departmentName) {
        return projectRepository.findByDepartmentName(departmentName);
    }

    // --- Task management ---

    public ProjectTask createTask(Long projectId, ProjectTask task) {
        Project project = getProjectById(projectId);
        task.setProject(project);
        task.setCreatedDate(new Date());
        task.setLastModified(new Date());
        if (task.getStatus() == null || task.getStatus().isEmpty()) {
            task.setStatus(ProjectTask.STATUS_TODO);
        }
        if (task.getPriority() == null || task.getPriority().isEmpty()) {
            task.setPriority(ProjectTask.PRIORITY_MEDIUM);
        }

        if (task.getAssigneeName() != null && !task.getAssigneeName().isEmpty()) {
            Optional<Employee> emp = employeeRepository.findByEmail(task.getAssigneeName());
            if (emp.isPresent()) {
                task.setAssignee(emp.get());
            }
        }

        return projectTaskRepository.save(task);
    }

    public ProjectTask updateTask(Long taskId, ProjectTask taskDetails) {
        Optional<ProjectTask> optionalTask = projectTaskRepository.findById(taskId);
        if (!optionalTask.isPresent()) {
            throw new EntityNotFoundException("Task not found with id: " + taskId);
        }
        ProjectTask task = optionalTask.get();
        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setStatus(taskDetails.getStatus());
        task.setPriority(taskDetails.getPriority());
        task.setAssigneeName(taskDetails.getAssigneeName());
        task.setDueDate(taskDetails.getDueDate());
        task.setEstimatedHours(taskDetails.getEstimatedHours());
        task.setActualHours(taskDetails.getActualHours());
        task.setLastModified(new Date());
        return projectTaskRepository.save(task);
    }

    public void deleteTask(Long taskId) {
        Optional<ProjectTask> optionalTask = projectTaskRepository.findById(taskId);
        if (!optionalTask.isPresent()) {
            throw new EntityNotFoundException("Task not found with id: " + taskId);
        }
        projectTaskRepository.delete(optionalTask.get());
    }

    public List<ProjectTask> getTasksByProject(Long projectId) {
        return projectTaskRepository.findByProjectId(projectId);
    }

    public List<ProjectTask> getTasksByStatus(String status) {
        return projectTaskRepository.findByStatus(status);
    }

    /**
     * Legacy: calculate project completion percentage using manual iteration
     */
    public Double calculateProjectCompletion(Long projectId) {
        List<ProjectTask> tasks = projectTaskRepository.findByProjectId(projectId);
        if (tasks.isEmpty()) {
            return Double.valueOf(0.0);
        }
        int totalTasks = tasks.size();
        int completedTasks = 0;
        for (int i = 0; i < tasks.size(); i++) {
            ProjectTask task = tasks.get(i);
            if (ProjectTask.STATUS_DONE.equals(task.getStatus())) {
                completedTasks = completedTasks + 1;
            }
        }
        double percentage = (double) completedTasks / (double) totalTasks * 100.0;
        return Double.valueOf(Math.round(percentage * 100.0) / 100.0);
    }

    /**
     * Legacy: build project summary using string concatenation
     */
    public String getProjectSummary(Project project) {
        String summary = "";
        summary = summary + "Project: " + project.getName();
        summary = summary + "\n";
        summary = summary + "Status: " + project.getStatus();
        summary = summary + "\n";
        summary = summary + "Department: " + project.getDepartmentName();
        summary = summary + "\n";
        if (project.getBudget() != null) {
            summary = summary + "Budget: $" + String.format("%.2f", project.getBudget());
            summary = summary + "\n";
        }
        Double completion = calculateProjectCompletion(project.getId());
        summary = summary + "Completion: " + completion + "%";
        return summary;
    }

    public ProjectDTO convertToDTO(Project project) {
        ProjectDTO dto = new ProjectDTO();
        dto.setId(project.getId());
        dto.setName(project.getName());
        dto.setDescription(project.getDescription());
        dto.setStatus(project.getStatus());
        dto.setBudget(project.getBudget());
        dto.setDepartmentName(project.getDepartmentName());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        if (project.getStartDate() != null) {
            dto.setStartDate(sdf.format(project.getStartDate()));
        }
        if (project.getEndDate() != null) {
            dto.setEndDate(sdf.format(project.getEndDate()));
        }
        if (project.getProjectManager() != null) {
            dto.setProjectManagerName(project.getProjectManager().getFirstName() + " " +
                    project.getProjectManager().getLastName());
        }

        List<ProjectTask> tasks = projectTaskRepository.findByProjectId(project.getId());
        dto.setTaskCount(Integer.valueOf(tasks.size()));
        int completed = 0;
        for (ProjectTask task : tasks) {
            if (ProjectTask.STATUS_DONE.equals(task.getStatus())) {
                completed = completed + 1;
            }
        }
        dto.setCompletedTaskCount(Integer.valueOf(completed));

        return dto;
    }

    public List<ProjectDTO> convertToDTOList(List<Project> projects) {
        List<ProjectDTO> dtoList = new ArrayList<ProjectDTO>();
        for (Project project : projects) {
            dtoList.add(convertToDTO(project));
        }
        return dtoList;
    }
}
