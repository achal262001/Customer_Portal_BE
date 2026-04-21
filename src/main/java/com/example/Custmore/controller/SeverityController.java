package com.example.Custmore.controller;

import com.example.Custmore.entity.Severity;
import com.example.Custmore.service.SeverityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/severities")
@RequiredArgsConstructor
public class SeverityController {

    private final SeverityService severityService;

    @GetMapping
    public List<Severity> getAll() {
        return severityService.getAll();
    }

    @GetMapping("/{id}")
    public Severity getById(@PathVariable Long id) {
        return severityService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Severity> create(@RequestBody Severity severity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(severityService.create(severity));
    }

    @PutMapping("/{id}")
    public Severity update(@PathVariable Long id, @RequestBody Severity severity) {
        return severityService.update(id, severity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        severityService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
