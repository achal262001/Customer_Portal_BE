package com.example.Custmore.service;

import com.example.Custmore.dto.TicketRequest;
import com.example.Custmore.entity.*;
import com.example.Custmore.entity.Module;  // explicit to resolve ambiguity with java.lang.Module
import com.example.Custmore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final ModuleRepository moduleRepository;
    private final EnvironmentRepository environmentRepository;
    private final CategoryRepository categoryRepository;
    private final SeverityRepository severityRepository;
    private final ClientRepository clientRepository;
    private final ProjectRepository projectRepository;
    private final TicketStatusRepository ticketStatusRepository;
    private final UserRepository userRepository;

    public List<Ticket> getAll() {
        return ticketRepository.findAll();
    }

    public Ticket getById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
    }

    public List<Ticket> getByProject(Long projectId) {
        return ticketRepository.findByProjectProjectId(projectId);
    }

    public List<Ticket> getByClient(Long clientId) {
        return ticketRepository.findByClientClientId(clientId);
    }

    public List<Ticket> getByStatus(Long statusId) {
        return ticketRepository.findByStatusStatusId(statusId);
    }

    public List<Ticket> getByProjectAndStatus(Long projectId, Long statusId) {
        return ticketRepository.findByProjectProjectIdAndStatusStatusId(projectId, statusId);
    }

    @Transactional
    public Ticket create(TicketRequest request) {
        // Status is always set to "Open" (id=1) on creation
        TicketStatus openStatus = ticketStatusRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Default 'Open' status not found. Please run the application once to seed lookup data."));

        Ticket.TicketBuilder builder = Ticket.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(openStatus)
                .dateOfCreation(LocalDateTime.now());

        if (request.getModuleId() != null && request.getModuleId() > 0) {
            builder.module(moduleRepository.findById(request.getModuleId())
                    .orElseThrow(() -> new RuntimeException("Module not found with id: " + request.getModuleId())));
        }
        if (request.getEnvironmentId() != null && request.getEnvironmentId() > 0) {
            builder.environment(environmentRepository.findById(request.getEnvironmentId())
                    .orElseThrow(() -> new RuntimeException("Environment not found with id: " + request.getEnvironmentId())));
        }
        if (request.getCategoryId() != null && request.getCategoryId() > 0) {
            builder.category(categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found with id: " + request.getCategoryId())));
        }
        if (request.getSeverityId() != null && request.getSeverityId() > 0) {
            builder.severity(severityRepository.findById(request.getSeverityId())
                    .orElseThrow(() -> new RuntimeException("Severity not found with id: " + request.getSeverityId())));
        }
        if (request.getClientId() != null && request.getClientId() > 0) {
            builder.client(clientRepository.findById(request.getClientId())
                    .orElseThrow(() -> new RuntimeException("Client not found with id: " + request.getClientId())));
        }
        if (request.getProjectId() != null && request.getProjectId() > 0) {
            projectRepository.findById(request.getProjectId()).ifPresent(builder::project);
        }
        if (request.getCreatedById() != null && request.getCreatedById() > 0) {
            builder.createdBy(userRepository.findById(request.getCreatedById())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getCreatedById())));
        }

        return ticketRepository.save(builder.build());
    }

    @Transactional
    public Ticket update(Long id, TicketRequest request) {
        Ticket ticket = getById(id);
        if (request.getTitle() != null) ticket.setTitle(request.getTitle());
        if (request.getDescription() != null) ticket.setDescription(request.getDescription());
        if (request.getModuleId() != null && request.getModuleId() > 0) {
            ticket.setModule(moduleRepository.findById(request.getModuleId())
                    .orElseThrow(() -> new RuntimeException("Module not found with id: " + request.getModuleId())));
        }
        if (request.getEnvironmentId() != null && request.getEnvironmentId() > 0) {
            ticket.setEnvironment(environmentRepository.findById(request.getEnvironmentId())
                    .orElseThrow(() -> new RuntimeException("Environment not found with id: " + request.getEnvironmentId())));
        }
        if (request.getCategoryId() != null && request.getCategoryId() > 0) {
            ticket.setCategory(categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found with id: " + request.getCategoryId())));
        }
        if (request.getSeverityId() != null && request.getSeverityId() > 0) {
            ticket.setSeverity(severityRepository.findById(request.getSeverityId())
                    .orElseThrow(() -> new RuntimeException("Severity not found with id: " + request.getSeverityId())));
        }
        if (request.getClientId() != null && request.getClientId() > 0) {
            ticket.setClient(clientRepository.findById(request.getClientId())
                    .orElseThrow(() -> new RuntimeException("Client not found with id: " + request.getClientId())));
        }
        if (request.getProjectId() != null && request.getProjectId() > 0) {
            ticket.setProject(projectRepository.findById(request.getProjectId())
                    .orElseThrow(() -> new RuntimeException("Project not found with id: " + request.getProjectId())));
        }
        if (request.getStatusId() != null && request.getStatusId() > 0) {
            ticket.setStatus(ticketStatusRepository.findById(request.getStatusId())
                    .orElseThrow(() -> new RuntimeException("TicketStatus not found with id: " + request.getStatusId())));
        }
        if (request.getCreatedById() != null && request.getCreatedById() > 0) {
            ticket.setCreatedBy(userRepository.findById(request.getCreatedById())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getCreatedById())));
        }
        return ticketRepository.save(ticket);
    }

    public void delete(Long id) {
        ticketRepository.deleteById(id);
    }
}
