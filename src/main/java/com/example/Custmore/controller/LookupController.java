package com.example.Custmore.controller;

import com.example.Custmore.dto.TicketLookupsResponse;
import com.example.Custmore.entity.Module;
import com.example.Custmore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lookups")
@RequiredArgsConstructor
public class LookupController {

    private final EnvironmentRepository environmentRepository;
    private final CategoryRepository categoryRepository;
    private final SeverityRepository severityRepository;
    private final TicketStatusRepository ticketStatusRepository;
    private final ModuleRepository moduleRepository;

    @GetMapping("/ticket-form")
    public TicketLookupsResponse ticketForm() {
        return TicketLookupsResponse.builder()
                .environments(environmentRepository.findAll())
                .categories(categoryRepository.findAll())
                .severities(severityRepository.findAll())
                .ticketStatuses(ticketStatusRepository.findAll())
                .modules(moduleRepository.findAll())
                .build();
    }
}
