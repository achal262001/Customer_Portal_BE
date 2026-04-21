package com.example.Custmore.controller;

import com.example.Custmore.entity.Environment;
import com.example.Custmore.service.EnvironmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/environments")
@RequiredArgsConstructor
public class EnvironmentController {

    private final EnvironmentService environmentService;

    @GetMapping
    public List<Environment> getAll() {
        return environmentService.getAll();
    }

    @GetMapping("/{id}")
    public Environment getById(@PathVariable Long id) {
        return environmentService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Environment> create(@RequestBody Environment environment) {
        return ResponseEntity.status(HttpStatus.CREATED).body(environmentService.create(environment));
    }

    @PutMapping("/{id}")
    public Environment update(@PathVariable Long id, @RequestBody Environment environment) {
        return environmentService.update(id, environment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        environmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
