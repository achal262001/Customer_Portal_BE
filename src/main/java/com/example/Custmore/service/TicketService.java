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

    private Module resolveModule(TicketRequest r) {
        if (r.getModuleId() == null || r.getModuleId() <= 0) return null;
        return moduleRepository.findById(r.getModuleId())
                .orElseThrow(() -> new RuntimeException("Module not found with id: " + r.getModuleId()));
    }

    private Environment resolveEnvironment(TicketRequest r) {
        if (r.getEnvironmentId() == null || r.getEnvironmentId() <= 0) return null;
        return environmentRepository.findById(r.getEnvironmentId())
                .orElseThrow(() -> new RuntimeException("Environment not found with id: " + r.getEnvironmentId()));
    }

    private Category resolveCategory(TicketRequest r) {

        System.out.println("Incoming Category ID from request: " + r.getCategoryId());

        if (r.getCategoryId() == null || r.getCategoryId() <= 0) {
            System.out.println("Category ID is null or invalid");
            return null;
        }

        System.out.println("Fetching Category from DB with ID: " + r.getCategoryId());

        Category category = categoryRepository.findById(r.getCategoryId())
                .orElse(null);

        if (category == null) {
            System.out.println("❌ Category NOT FOUND for ID: " + r.getCategoryId());
            throw new RuntimeException("Category not found with id: " + r.getCategoryId());
        }

        System.out.println("✅ Category FOUND: " + category.getCategoryId() + " - " + category.getName());

        return category;
    }

    private Severity resolveSeverity(TicketRequest r) {
        if (r.getSeverityId() == null || r.getSeverityId() <= 0) return null;
        return severityRepository.findById(r.getSeverityId())
                .orElseThrow(() -> new RuntimeException("Severity not found with id: " + r.getSeverityId()));
    }

    private Client resolveClient(TicketRequest r) {
        if (r.getClientId() == null || r.getClientId() <= 0) return null;
        return clientRepository.findById(r.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + r.getClientId()));
    }

    private TicketStatus resolveStatus(TicketRequest r) {
        if (r.getStatusId() == null || r.getStatusId() <= 0) return null;
        return ticketStatusRepository.findById(r.getStatusId())
                .orElseThrow(() -> new RuntimeException("Status not found with id: " + r.getStatusId()));
    }

    private Project resolveProject(TicketRequest r) {
        if (r.getProjectId() == null || r.getProjectId() <= 0) return null;
        return projectRepository.findById(r.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + r.getProjectId()));
    }

    @Transactional
    public Ticket create(TicketRequest request) {
        TicketStatus openStatus = ticketStatusRepository.findByName("Open")
                .orElseThrow(() -> new RuntimeException("Default 'Open' status not found in ticket_statuses table."));

        Ticket.TicketBuilder builder = Ticket.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(openStatus)
                .dateOfCreation(LocalDateTime.now())
                .module(resolveModule(request))
                .environment(resolveEnvironment(request))
                .category(resolveCategory(request))
                .severity(resolveSeverity(request))
                .client(resolveClient(request))
                .project(resolveProject(request));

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

        Module module = resolveModule(request);
        if (module != null) ticket.setModule(module);

        Environment environment = resolveEnvironment(request);
        if (environment != null) ticket.setEnvironment(environment);

        Category category = resolveCategory(request);
        if (category != null) ticket.setCategory(category);

        Severity severity = resolveSeverity(request);
        if (severity != null) ticket.setSeverity(severity);

        Client client = resolveClient(request);
        if (client != null) ticket.setClient(client);

        Project project = resolveProject(request);
        if (project != null) ticket.setProject(project);

        TicketStatus status = resolveStatus(request);
        if (status != null) ticket.setStatus(status);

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
