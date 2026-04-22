package com.example.Custmore.controller;

import com.example.Custmore.dto.CommunicationTicketResponse;
import com.example.Custmore.dto.MessageResponse;
import com.example.Custmore.dto.NotificationResponse;
import com.example.Custmore.dto.SendMessageRequest;
import com.example.Custmore.service.CommunicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/communication")
@RequiredArgsConstructor
public class CommunicationController {

    private final CommunicationService communicationService;

    @GetMapping("/tickets")
    public List<CommunicationTicketResponse> getTickets(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long clientId) {
        return communicationService.getTickets(status, clientId);
    }

    @GetMapping("/tickets/{ticketId}/messages")
    public List<MessageResponse> getMessages(@PathVariable Long ticketId) {
        return communicationService.getMessages(ticketId);
    }

    @PostMapping("/tickets/{ticketId}/messages")
    public ResponseEntity<MessageResponse> sendMessage(
            @PathVariable Long ticketId,
            @RequestBody SendMessageRequest request) {
        MessageResponse response = communicationService.sendMessage(ticketId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/messages")
    public List<MessageResponse> getAllMessages(
            @RequestParam(required = false) Long ticketId) {
        if (ticketId != null) {
            return communicationService.getMessages(ticketId);
        }
        return List.of();
    }

    @PostMapping("/send")
    public ResponseEntity<MessageResponse> send(@RequestBody SendMessageRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                communicationService.sendMessage(null, request)
        );
    }

    @GetMapping("/notifications")
    public List<NotificationResponse> getNotifications() {
        return communicationService.getNotifications();
    }
}
