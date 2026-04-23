package com.example.Custmore.controller;

import com.example.Custmore.dto.TicketGenerationRequest;
import com.example.Custmore.dto.TicketGenerationResponse;
import com.example.Custmore.service.TicketGenerationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ticket")
@RequiredArgsConstructor
@Slf4j
public class TicketGenerationController {

    private final TicketGenerationService ticketGenerationService;

    @PostMapping("/generate")
    public ResponseEntity<?> generate(@RequestBody TicketGenerationRequest request) {
        if (request.getDescription() == null || request.getDescription().isBlank()) {
            return ResponseEntity.badRequest().body("description is required");
        }
        try {
            TicketGenerationResponse response = ticketGenerationService.generate(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException ex) {
            log.error("Ticket generation failed: {}", ex.getMessage());
            return ResponseEntity.status(503).body("LLM service unavailable: " + ex.getMessage());
        }
    }
}
