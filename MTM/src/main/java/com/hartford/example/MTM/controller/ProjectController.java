package com.hartford.example.MTM.controller;


import com.hartford.example.MTM.entity.Employee;
import com.hartford.example.MTM.entity.Project;
import com.hartford.example.MTM.service.EmployeeService;
import com.hartford.example.MTM.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }
    @PostMapping("/save")
    public ResponseEntity saveProject(@RequestBody Project project){
        Project savedProject = projectService.saveProject(project);
        return new ResponseEntity(HttpStatus.CREATED);
    }
    @GetMapping("/projects")
    public List<Project> getAllProjects(){
        return projectService.getAllProjects();
    }
}
