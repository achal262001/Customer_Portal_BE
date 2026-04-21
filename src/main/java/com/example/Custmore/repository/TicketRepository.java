package com.example.Custmore.repository;

import com.example.Custmore.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByProjectProjectId(Long projectId);
    List<Ticket> findByClientClientId(Long clientId);
    List<Ticket> findByStatusStatusId(Long statusId);
    List<Ticket> findByCreatedByUserId(Long userId);
    List<Ticket> findBySeveritySeverityId(Long severityId);
    List<Ticket> findByProjectProjectIdAndStatusStatusId(Long projectId, Long statusId);
}
