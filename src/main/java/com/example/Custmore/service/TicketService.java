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
import java.util.Optional;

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
    private final MilestoneRepository milestoneRepository;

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

    // Resolve helpers — ID takes priority, name is the fallback
    private Optional<Module> resolveModule(TicketRequest r) {
        if (r.getModuleId() != null && r.getModuleId() > 0)
            return moduleRepository.findById(r.getModuleId());
        if (r.getModule() != null && !r.getModule().isBlank())
            return moduleRepository.findByName(r.getModule());
        return Optional.empty();
    }

    private Optional<Environment> resolveEnvironment(TicketRequest r) {
        if (r.getEnvironmentId() != null && r.getEnvironmentId() > 0)
            return environmentRepository.findById(r.getEnvironmentId());
        if (r.getEnvironment() != null && !r.getEnvironment().isBlank())
            return environmentRepository.findByName(r.getEnvironment());
        return Optional.empty();
    }

    private Optional<Category> resolveCategory(TicketRequest r) {
        if (r.getCategoryId() != null && r.getCategoryId() > 0)
            return categoryRepository.findById(r.getCategoryId());
        if (r.getCategory() != null && !r.getCategory().isBlank())
            return categoryRepository.findByName(r.getCategory());
        return Optional.empty();
    }

    private Optional<Severity> resolveSeverity(TicketRequest r) {
        if (r.getSeverityId() != null && r.getSeverityId() > 0)
            return severityRepository.findById(r.getSeverityId());
        if (r.getSeverity() != null && !r.getSeverity().isBlank())
            return severityRepository.findByLabelIgnoreCase(r.getSeverity());
        // AI flow sends priority ("High"/"Medium"/"Low") instead of severity label
        if (r.getPriority() != null && !r.getPriority().isBlank()) {
            String label = switch (r.getPriority().trim().toLowerCase()) {
                case "high"   -> "Severity 1 (High)";
                case "medium" -> "Severity 2 (Moderate)";
                case "low"    -> "Severity 3 (Minor)";
                default       -> r.getPriority();
            };
            return severityRepository.findByLabelIgnoreCase(label);
        }
        return Optional.empty();
    }

    private Optional<Client> resolveClient(TicketRequest r) {
        if (r.getClientId() != null && r.getClientId() > 0)
            return clientRepository.findById(r.getClientId());
        if (r.getClient() != null && !r.getClient().isBlank())
            return clientRepository.findByNameIgnoreCase(r.getClient());
        return Optional.empty();
    }

    private Optional<TicketStatus> resolveStatus(TicketRequest r) {
        if (r.getStatusId() != null && r.getStatusId() > 0)
            return ticketStatusRepository.findById(r.getStatusId());
        if (r.getStatus() != null && !r.getStatus().isBlank())
            return ticketStatusRepository.findByName(r.getStatus());
        return Optional.empty();
    }

    private Optional<Project> resolveProject(TicketRequest r) {
        if (r.getProjectId() != null && r.getProjectId() > 0)
            return projectRepository.findById(r.getProjectId());
        if (r.getProject() != null && !r.getProject().isBlank())
            return projectRepository.findByTitleIgnoreCase(r.getProject());
        return Optional.empty();
    }

    @Transactional
    public Ticket create(TicketRequest request) {
        TicketStatus openStatus = ticketStatusRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Default 'Open' status not found."));

        Ticket.TicketBuilder builder = Ticket.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(openStatus)
                .dateOfCreation(LocalDateTime.now());

        resolveModule(request).ifPresent(builder::module);
        resolveEnvironment(request).ifPresent(builder::environment);
        resolveCategory(request).ifPresent(builder::category);
        resolveSeverity(request).ifPresent(builder::severity);
        resolveClient(request).ifPresent(builder::client);
        resolveProject(request).ifPresent(builder::project);

        if (request.getCreatedById() != null && request.getCreatedById() > 0) {
            builder.createdBy(userRepository.findById(request.getCreatedById())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getCreatedById())));
        }
        if (request.getDeliverySpocId() != null && request.getDeliverySpocId() > 0) {
            builder.deliverySpoc(userRepository.findById(request.getDeliverySpocId())
                    .orElseThrow(() -> new RuntimeException("Delivery SPOC not found with id: " + request.getDeliverySpocId())));
        }
        if (request.getMilestoneId() != null && request.getMilestoneId() > 0) {
            builder.milestone(milestoneRepository.findById(request.getMilestoneId())
                    .orElseThrow(() -> new RuntimeException("Milestone not found with id: " + request.getMilestoneId())));
        }

        return ticketRepository.save(builder.build());
    }

    @Transactional
    public Ticket update(Long id, TicketRequest request) {
        Ticket ticket = getById(id);

        if (request.getTitle() != null) ticket.setTitle(request.getTitle());
        if (request.getDescription() != null) ticket.setDescription(request.getDescription());

        resolveModule(request).ifPresent(ticket::setModule);
        resolveEnvironment(request).ifPresent(ticket::setEnvironment);
        resolveCategory(request).ifPresent(ticket::setCategory);
        resolveSeverity(request).ifPresent(ticket::setSeverity);
        resolveClient(request).ifPresent(ticket::setClient);
        resolveProject(request).ifPresent(ticket::setProject);

        resolveStatus(request).ifPresent(ticket::setStatus);
        if (request.getCreatedById() != null && request.getCreatedById() > 0) {
            ticket.setCreatedBy(userRepository.findById(request.getCreatedById())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getCreatedById())));
        }
        if (request.getDeliverySpocId() != null && request.getDeliverySpocId() > 0) {
            ticket.setDeliverySpoc(userRepository.findById(request.getDeliverySpocId())
                    .orElseThrow(() -> new RuntimeException("Delivery SPOC not found with id: " + request.getDeliverySpocId())));
        }
        if (request.getMilestoneId() != null && request.getMilestoneId() > 0) {
            ticket.setMilestone(milestoneRepository.findById(request.getMilestoneId())
                    .orElseThrow(() -> new RuntimeException("Milestone not found with id: " + request.getMilestoneId())));
        }

        return ticketRepository.save(ticket);
    }

    public void delete(Long id) {
        ticketRepository.deleteById(id);
    }
}
