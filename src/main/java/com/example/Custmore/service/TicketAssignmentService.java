package com.example.Custmore.service;

import com.example.Custmore.dto.TicketAssignmentRequest;
import com.example.Custmore.entity.Ticket;
import com.example.Custmore.entity.TicketAssignment;
import com.example.Custmore.entity.User;
import com.example.Custmore.repository.TicketAssignmentRepository;
import com.example.Custmore.repository.TicketRepository;
import com.example.Custmore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketAssignmentService {

    private final TicketAssignmentRepository ticketAssignmentRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public List<TicketAssignment> getByTicket(Long ticketId) {
        return ticketAssignmentRepository.findByTicketTicketId(ticketId);
    }

    public List<TicketAssignment> getCurrentByTicket(Long ticketId) {
        return ticketAssignmentRepository.findByTicketTicketIdAndIsCurrentTrue(ticketId);
    }

    public List<TicketAssignment> getByAssignedTo(Long userId) {
        return ticketAssignmentRepository.findByAssignedToUserId(userId);
    }

    public TicketAssignment getById(Long id) {
        return ticketAssignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TicketAssignment not found with id: " + id));
    }

    @Transactional
    public TicketAssignment create(TicketAssignmentRequest request) {
        Ticket ticket = ticketRepository.findById(request.getTicketId())
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + request.getTicketId()));
        User assignedBy = userRepository.findById(request.getAssignedById())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getAssignedById()));
        User assignedTo = userRepository.findById(request.getAssignedToId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getAssignedToId()));

        TicketAssignment assignment = TicketAssignment.builder()
                .ticket(ticket)
                .assignedBy(assignedBy)
                .assignedTo(assignedTo)
                .dateOfAssignment(request.getDateOfAssignment())
                .isCurrent(request.getIsCurrent() != null ? request.getIsCurrent() : false)
                .build();
        return ticketAssignmentRepository.save(assignment);
    }

    @Transactional
    public TicketAssignment update(Long id, TicketAssignmentRequest request) {
        TicketAssignment assignment = getById(id);
        if (request.getDateOfAssignment() != null) assignment.setDateOfAssignment(request.getDateOfAssignment());
        if (request.getIsCurrent() != null) assignment.setIsCurrent(request.getIsCurrent());
        return ticketAssignmentRepository.save(assignment);
    }

    public void delete(Long id) {
        ticketAssignmentRepository.deleteById(id);
    }
}
