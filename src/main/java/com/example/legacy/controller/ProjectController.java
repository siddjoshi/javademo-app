package com.example.legacy.controller;

import com.example.legacy.dto.ProjectDTO;
import com.example.legacy.model.Project;
import com.example.legacy.model.ProjectTask;
import com.example.legacy.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<ProjectDTO>> getAllProjects(HttpServletRequest request) {
        List<Project> projects = projectService.getAllProjects();
        List<ProjectDTO> dtoList = projectService.convertToDTOList(projects);
        return new ResponseEntity<List<ProjectDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<ProjectDTO> getProjectById(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);
        ProjectDTO dto = projectService.convertToDTO(project);
        return new ResponseEntity<ProjectDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "", method = RequestMethod.POST)
    public ResponseEntity<ProjectDTO> createProject(@Valid @RequestBody Project project,
                                                     HttpServletRequest request) {
        Project savedProject = projectService.createProject(project);
        ProjectDTO dto = projectService.convertToDTO(savedProject);
        return new ResponseEntity<ProjectDTO>(dto, HttpStatus.CREATED);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<ProjectDTO> updateProject(@PathVariable Long id,
                                                     @Valid @RequestBody Project projectDetails) {
        Project updatedProject = projectService.updateProject(id, projectDetails);
        ProjectDTO dto = projectService.convertToDTO(updatedProject);
        return new ResponseEntity<ProjectDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Map<String, Boolean>> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        Map<String, Boolean> response = new HashMap<String, Boolean>();
        response.put("deleted", Boolean.TRUE);
        return new ResponseEntity<Map<String, Boolean>>(response, HttpStatus.OK);
    }

    @RequestMapping(value = "/status/{status}", method = RequestMethod.GET)
    public ResponseEntity<List<ProjectDTO>> getProjectsByStatus(@PathVariable String status) {
        List<Project> projects = projectService.getProjectsByStatus(status);
        List<ProjectDTO> dtoList = projectService.convertToDTOList(projects);
        return new ResponseEntity<List<ProjectDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/department/{departmentName}", method = RequestMethod.GET)
    public ResponseEntity<List<ProjectDTO>> getProjectsByDepartment(@PathVariable String departmentName) {
        List<Project> projects = projectService.getProjectsByDepartment(departmentName);
        List<ProjectDTO> dtoList = projectService.convertToDTOList(projects);
        return new ResponseEntity<List<ProjectDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}/completion", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Object>> getProjectCompletion(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);
        Double completion = projectService.calculateProjectCompletion(id);
        Map<String, Object> response = new HashMap<String, Object>();
        response.put("projectName", project.getName());
        response.put("completionPercentage", completion);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}/summary", method = RequestMethod.GET)
    public ResponseEntity<Map<String, String>> getProjectSummary(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);
        String summary = projectService.getProjectSummary(project);
        Map<String, String> response = new HashMap<String, String>();
        response.put("summary", summary);
        return new ResponseEntity<Map<String, String>>(response, HttpStatus.OK);
    }

    // --- Task endpoints ---

    @RequestMapping(value = "/{projectId}/tasks", method = RequestMethod.GET)
    public ResponseEntity<List<ProjectTask>> getTasksByProject(@PathVariable Long projectId) {
        List<ProjectTask> tasks = projectService.getTasksByProject(projectId);
        return new ResponseEntity<List<ProjectTask>>(tasks, HttpStatus.OK);
    }

    @RequestMapping(value = "/{projectId}/tasks", method = RequestMethod.POST)
    public ResponseEntity<ProjectTask> createTask(@PathVariable Long projectId,
                                                   @Valid @RequestBody ProjectTask task) {
        ProjectTask savedTask = projectService.createTask(projectId, task);
        return new ResponseEntity<ProjectTask>(savedTask, HttpStatus.CREATED);
    }

    @RequestMapping(value = "/tasks/{taskId}", method = RequestMethod.PUT)
    public ResponseEntity<ProjectTask> updateTask(@PathVariable Long taskId,
                                                   @Valid @RequestBody ProjectTask taskDetails) {
        ProjectTask updatedTask = projectService.updateTask(taskId, taskDetails);
        return new ResponseEntity<ProjectTask>(updatedTask, HttpStatus.OK);
    }

    @RequestMapping(value = "/tasks/{taskId}", method = RequestMethod.DELETE)
    public ResponseEntity<Map<String, Boolean>> deleteTask(@PathVariable Long taskId) {
        projectService.deleteTask(taskId);
        Map<String, Boolean> response = new HashMap<String, Boolean>();
        response.put("deleted", Boolean.TRUE);
        return new ResponseEntity<Map<String, Boolean>>(response, HttpStatus.OK);
    }
}
