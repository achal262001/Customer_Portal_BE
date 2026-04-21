package com.example.Custmore.controller;

import com.example.Custmore.dto.TicketRequest;
import com.example.Custmore.entity.Ticket;
import com.example.Custmore.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @GetMapping
    public List<Ticket> getAll() {
        return ticketService.getAll();
    }

    @GetMapping("/{id}")
    public Ticket getById(@PathVariable Long id) {
        return ticketService.getById(id);
    }

    @GetMapping("/by-project/{projectId}")
    public List<Ticket> getByProject(@PathVariable Long projectId) {
        return ticketService.getByProject(projectId);
    }

    @GetMapping("/by-client/{clientId}")
    public List<Ticket> getByClient(@PathVariable Long clientId) {
        return ticketService.getByClient(clientId);
    }

    @GetMapping("/by-status/{statusId}")
    public List<Ticket> getByStatus(@PathVariable Long statusId) {
        return ticketService.getByStatus(statusId);
    }

    @GetMapping("/by-project/{projectId}/status/{statusId}")
    public List<Ticket> getByProjectAndStatus(@PathVariable Long projectId, @PathVariable Long statusId) {
        return ticketService.getByProjectAndStatus(projectId, statusId);
    }

    @PostMapping
    public ResponseEntity<Ticket> create(@RequestBody TicketRequest request) {

        // Add a breakpoint or log here to confirm request is received
        System.out.println("📩 Received TicketRequest: " + request);

        try {
            Ticket created = ticketService.create(request);
            System.out.println("✅ Ticket created: " + created);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);

        } catch (Exception e) {
            // This will print the EXACT error in your terminal
            System.out.println("❌ Error creating ticket: " + e.getMessage());
            e.printStackTrace();
            throw e; // re-throw so Spring still returns the error response
        }
    }
    @PutMapping("/{id}")
    public Ticket update(@PathVariable Long id, @RequestBody TicketRequest request) {
        return ticketService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ticketService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
