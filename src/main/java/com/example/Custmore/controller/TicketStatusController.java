package com.example.Custmore.controller;

import com.example.Custmore.entity.TicketStatus;
import com.example.Custmore.service.TicketStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-statuses")
@RequiredArgsConstructor
public class TicketStatusController {

    private final TicketStatusService ticketStatusService;

    @GetMapping
    public List<TicketStatus> getAll() {
        return ticketStatusService.getAll();
    }

    @GetMapping("/{id}")
    public TicketStatus getById(@PathVariable Long id) {
        return ticketStatusService.getById(id);
    }

    @PostMapping
    public ResponseEntity<TicketStatus> create(@RequestBody TicketStatus status) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketStatusService.create(status));
    }

    @PutMapping("/{id}")
    public TicketStatus update(@PathVariable Long id, @RequestBody TicketStatus status) {
        return ticketStatusService.update(id, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ticketStatusService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
