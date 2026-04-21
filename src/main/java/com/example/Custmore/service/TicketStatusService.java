package com.example.Custmore.service;

import com.example.Custmore.entity.TicketStatus;
import com.example.Custmore.repository.TicketStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketStatusService {

    private final TicketStatusRepository ticketStatusRepository;

    public List<TicketStatus> getAll() {
        return ticketStatusRepository.findAll();
    }

    public TicketStatus getById(Long id) {
        return ticketStatusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TicketStatus not found with id: " + id));
    }

    public TicketStatus create(TicketStatus status) {
        return ticketStatusRepository.save(status);
    }

    public TicketStatus update(Long id, TicketStatus request) {
        TicketStatus status = getById(id);
        status.setName(request.getName());
        return ticketStatusRepository.save(status);
    }

    public void delete(Long id) {
        ticketStatusRepository.deleteById(id);
    }
}
