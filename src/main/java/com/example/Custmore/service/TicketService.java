package com.example.Custmore.service;

import com.example.Custmore.entity.Ticket;
import java.util.List;
import java.util.Optional;

public interface TicketService {
    Ticket saveTicket(Ticket ticket);
    Optional<Ticket> getTicketById(Long id);
    List<Ticket> getAllTickets();
    void deleteTicket(Long id);
}
