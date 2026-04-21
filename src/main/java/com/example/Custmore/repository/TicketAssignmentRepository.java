package com.example.Custmore.repository;

import com.example.Custmore.entity.TicketAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketAssignmentRepository extends JpaRepository<TicketAssignment, Long> {
    List<TicketAssignment> findByTicketTicketId(Long ticketId);
    List<TicketAssignment> findByAssignedToUserId(Long userId);
    List<TicketAssignment> findByTicketTicketIdAndIsCurrentTrue(Long ticketId);
}
