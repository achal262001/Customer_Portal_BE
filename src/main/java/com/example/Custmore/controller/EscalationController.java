package com.example.Custmore.controller;

import com.example.Custmore.dto.EscalationRequest;
import com.example.Custmore.entity.Escalation;
import com.example.Custmore.service.EscalationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/escalations")
@RequiredArgsConstructor
public class EscalationController {

    private final EscalationService escalationService;

    @GetMapping("/{id}")
    public Escalation getById(@PathVariable Long id) {
        return escalationService.getById(id);
    }

    @GetMapping("/by-ticket/{ticketId}")
    public List<Escalation> getByTicket(@PathVariable Long ticketId) {
        return escalationService.getByTicket(ticketId);
    }

    @GetMapping("/by-assignee/{userId}")
    public List<Escalation> getByAssignedTo(@PathVariable Long userId) {
        return escalationService.getByAssignedTo(userId);
    }

    @GetMapping("/unresolved")
    public List<Escalation> getUnresolved() {
        return escalationService.getUnresolved();
    }

    @PostMapping
    public ResponseEntity<Escalation> create(@RequestBody EscalationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(escalationService.create(request));
    }

    @PutMapping("/{id}")
    public Escalation update(@PathVariable Long id, @RequestBody EscalationRequest request) {
        return escalationService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        escalationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
