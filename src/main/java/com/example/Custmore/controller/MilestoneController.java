package com.example.Custmore.controller;

import com.example.Custmore.dto.MilestoneRequest;
import com.example.Custmore.entity.Milestone;
import com.example.Custmore.service.MilestoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/milestones")
@RequiredArgsConstructor
public class MilestoneController {

    private final MilestoneService milestoneService;

    @GetMapping
    public List<Milestone> getAll() {
        return milestoneService.getAll();
    }

    @GetMapping("/{id}")
    public Milestone getById(@PathVariable Long id) {
        return milestoneService.getById(id);
    }

    @GetMapping("/by-project/{projectId}")
    public List<Milestone> getByProject(@PathVariable Long projectId) {
        return milestoneService.getByProject(projectId);
    }

    @GetMapping("/by-project/{projectId}/pending")
    public List<Milestone> getPendingByProject(@PathVariable Long projectId) {
        return milestoneService.getPendingByProject(projectId);
    }

    @PostMapping
    public ResponseEntity<Milestone> create(@RequestBody MilestoneRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(milestoneService.create(request));
    }

    @PutMapping("/{id}")
    public Milestone update(@PathVariable Long id, @RequestBody MilestoneRequest request) {
        return milestoneService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        milestoneService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
