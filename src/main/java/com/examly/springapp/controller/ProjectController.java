package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Project;
import com.examly.springapp.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Project> addProject(@RequestBody Project project) {
        return new ResponseEntity<>(service.addProject(project), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Project> getAllProjects() {
        return service.getAllProjects();
    }

    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return service.getProjectById(id);
    }

    @PutMapping("/{id}")
    public Project updateProject(@PathVariable Long id,
                                 @RequestBody Project project) {
        return service.updateProject(id, project);
    }

   @GetMapping("/status/{status}")
public ResponseEntity<?> getProjectsByStatus(@PathVariable String status) {
    List<Project> projects = service.getProjectsByStatus(status);

    if (projects.isEmpty()) {
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body("No projects found with status: " + status);
    }

    return ResponseEntity.ok(projects);
}

}
