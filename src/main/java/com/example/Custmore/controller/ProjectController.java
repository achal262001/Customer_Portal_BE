package com.example.Custmore.controller;

import com.example.Custmore.dto.ProjectRequest;
import com.example.Custmore.entity.Project;
import com.example.Custmore.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    public List<Project> getAll() {
        return projectService.getAll();
    }

    @GetMapping("/{id}")
    public Project getById(@PathVariable Long id) {
        return projectService.getById(id);
    }

    @GetMapping("/by-client/{clientId}")
    public List<Project> getByClient(@PathVariable Long clientId) {
        return projectService.getByClient(clientId);
    }

    @GetMapping("/by-lead/{userId}")
    public List<Project> getByLeadUser(@PathVariable Long userId) {
        return projectService.getByLeadUser(userId);
    }

    @GetMapping("/by-status/{statusId}")
    public List<Project> getByStatus(@PathVariable Long statusId) {
        return projectService.getByStatus(statusId);
    }

    @PostMapping
    public ResponseEntity<Project> create(@RequestBody ProjectRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.create(request));
    }

    @PutMapping("/{id}")
    public Project update(@PathVariable Long id, @RequestBody ProjectRequest request) {
        return projectService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        projectService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
