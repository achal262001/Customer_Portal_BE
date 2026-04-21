package com.example.Custmore.controller;

import com.example.Custmore.dto.TeamRequest;
import com.example.Custmore.entity.Team;
import com.example.Custmore.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @GetMapping
    public List<Team> getAll() {
        return teamService.getAll();
    }

    @GetMapping("/{id}")
    public Team getById(@PathVariable Long id) {
        return teamService.getById(id);
    }

    @GetMapping("/by-client/{clientId}")
    public List<Team> getByClient(@PathVariable Long clientId) {
        return teamService.getByClient(clientId);
    }

    @GetMapping("/by-department/{departmentId}")
    public List<Team> getByDepartment(@PathVariable Long departmentId) {
        return teamService.getByDepartment(departmentId);
    }

    @PostMapping
    public ResponseEntity<Team> create(@RequestBody TeamRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teamService.create(request));
    }

    @PutMapping("/{id}")
    public Team update(@PathVariable Long id, @RequestBody TeamRequest request) {
        return teamService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        teamService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
