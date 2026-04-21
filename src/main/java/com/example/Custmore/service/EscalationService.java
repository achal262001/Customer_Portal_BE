package com.example.Custmore.service;

import com.example.Custmore.dto.EscalationRequest;
import com.example.Custmore.entity.Escalation;
import com.example.Custmore.entity.Ticket;
import com.example.Custmore.entity.User;
import com.example.Custmore.repository.EscalationRepository;
import com.example.Custmore.repository.TicketRepository;
import com.example.Custmore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EscalationService {

    private final EscalationRepository escalationRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public List<Escalation> getByTicket(Long ticketId) {
        return escalationRepository.findByTicketTicketId(ticketId);
    }

    public List<Escalation> getByAssignedTo(Long userId) {
        return escalationRepository.findByAssignedToUserId(userId);
    }

    public List<Escalation> getUnresolved() {
        return escalationRepository.findByResolvedAtIsNull();
    }

    public Escalation getById(Long id) {
        return escalationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Escalation not found with id: " + id));
    }

    @Transactional
    public Escalation create(EscalationRequest request) {
        Ticket ticket = ticketRepository.findById(request.getTicketId())
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + request.getTicketId()));
        User escalatedBy = userRepository.findById(request.getEscalatedById())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getEscalatedById()));
        User assignedTo = userRepository.findById(request.getAssignedToId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getAssignedToId()));

        Escalation escalation = Escalation.builder()
                .ticket(ticket)
                .escalatedBy(escalatedBy)
                .assignedTo(assignedTo)
                .reason(request.getReason())
                .estimatedTimeHours(request.getEstimatedTimeHours())
                .resolvedAt(request.getResolvedAt())
                .build();
        return escalationRepository.save(escalation);
    }

    @Transactional
    public Escalation update(Long id, EscalationRequest request) {
        Escalation escalation = getById(id);
        if (request.getReason() != null) escalation.setReason(request.getReason());
        if (request.getEstimatedTimeHours() != null) escalation.setEstimatedTimeHours(request.getEstimatedTimeHours());
        if (request.getResolvedAt() != null) escalation.setResolvedAt(request.getResolvedAt());
        if (request.getAssignedToId() != null) {
            escalation.setAssignedTo(userRepository.findById(request.getAssignedToId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getAssignedToId())));
        }
        return escalationRepository.save(escalation);
    }

    public void delete(Long id) {
        escalationRepository.deleteById(id);
    }
}
