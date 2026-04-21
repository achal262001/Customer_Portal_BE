package com.example.Custmore.controller;

import com.example.Custmore.dto.TicketAssignmentRequest;
import com.example.Custmore.entity.TicketAssignment;
import com.example.Custmore.service.TicketAssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-assignments")
@RequiredArgsConstructor
public class TicketAssignmentController {

    private final TicketAssignmentService ticketAssignmentService;

    @GetMapping("/{id}")
    public TicketAssignment getById(@PathVariable Long id) {
        return ticketAssignmentService.getById(id);
    }

    @GetMapping("/by-ticket/{ticketId}")
    public List<TicketAssignment> getByTicket(@PathVariable Long ticketId) {
        return ticketAssignmentService.getByTicket(ticketId);
    }

    @GetMapping("/by-ticket/{ticketId}/current")
    public List<TicketAssignment> getCurrentByTicket(@PathVariable Long ticketId) {
        return ticketAssignmentService.getCurrentByTicket(ticketId);
    }

    @GetMapping("/by-assignee/{userId}")
    public List<TicketAssignment> getByAssignedTo(@PathVariable Long userId) {
        return ticketAssignmentService.getByAssignedTo(userId);
    }

    @PostMapping
    public ResponseEntity<TicketAssignment> create(@RequestBody TicketAssignmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketAssignmentService.create(request));
    }

    @PutMapping("/{id}")
    public TicketAssignment update(@PathVariable Long id, @RequestBody TicketAssignmentRequest request) {
        return ticketAssignmentService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ticketAssignmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
