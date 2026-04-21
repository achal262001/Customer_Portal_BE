package com.example.Custmore.controller;

import com.example.Custmore.entity.ProjectStatus;
import com.example.Custmore.service.ProjectStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-statuses")
@RequiredArgsConstructor
public class ProjectStatusController {

    private final ProjectStatusService projectStatusService;

    @GetMapping
    public List<ProjectStatus> getAll() {
        return projectStatusService.getAll();
    }

    @GetMapping("/{id}")
    public ProjectStatus getById(@PathVariable Long id) {
        return projectStatusService.getById(id);
    }

    @PostMapping
    public ResponseEntity<ProjectStatus> create(@RequestBody ProjectStatus status) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectStatusService.create(status));
    }

    @PutMapping("/{id}")
    public ProjectStatus update(@PathVariable Long id, @RequestBody ProjectStatus status) {
        return projectStatusService.update(id, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        projectStatusService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
