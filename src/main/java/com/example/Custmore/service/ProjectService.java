package com.example.Custmore.service;

import com.example.Custmore.dto.ProjectRequest;
import com.example.Custmore.entity.Client;
import com.example.Custmore.entity.Project;
import com.example.Custmore.entity.ProjectStatus;
import com.example.Custmore.entity.User;
import com.example.Custmore.repository.ClientRepository;
import com.example.Custmore.repository.ProjectRepository;
import com.example.Custmore.repository.ProjectStatusRepository;
import com.example.Custmore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ClientRepository clientRepository;
    private final UserRepository userRepository;
    private final ProjectStatusRepository projectStatusRepository;

    public List<Project> getAll() {
        return projectRepository.findAll();
    }

    public Project getById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }

    public List<Project> getByClient(Long clientId) {
        return projectRepository.findByClientClientId(clientId);
    }

    public List<Project> getByLeadUser(Long userId) {
        return projectRepository.findByLeadUserUserId(userId);
    }

    public List<Project> getByStatus(Long statusId) {
        return projectRepository.findByStatusStatusId(statusId);
    }

    @Transactional
    public Project create(ProjectRequest request) {
        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + request.getClientId()));
        User leadUser = userRepository.findById(request.getLeadUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getLeadUserId()));
        ProjectStatus status = projectStatusRepository.findById(request.getStatusId())
                .orElseThrow(() -> new RuntimeException("ProjectStatus not found with id: " + request.getStatusId()));

        Project project = Project.builder()
                .title(request.getTitle())
                .client(client)
                .leadUser(leadUser)
                .status(status)
                .progressPercentage(request.getProgressPercentage())
                .dateOfCreation(request.getDateOfCreation())
                .build();
        return projectRepository.save(project);
    }

    @Transactional
    public Project update(Long id, ProjectRequest request) {
        Project project = getById(id);
        if (request.getTitle() != null) project.setTitle(request.getTitle());
        if (request.getProgressPercentage() != null) project.setProgressPercentage(request.getProgressPercentage());
        if (request.getDateOfCreation() != null) project.setDateOfCreation(request.getDateOfCreation());
        if (request.getClientId() != null) {
            project.setClient(clientRepository.findById(request.getClientId())
                    .orElseThrow(() -> new RuntimeException("Client not found with id: " + request.getClientId())));
        }
        if (request.getLeadUserId() != null) {
            project.setLeadUser(userRepository.findById(request.getLeadUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getLeadUserId())));
        }
        if (request.getStatusId() != null) {
            project.setStatus(projectStatusRepository.findById(request.getStatusId())
                    .orElseThrow(() -> new RuntimeException("ProjectStatus not found with id: " + request.getStatusId())));
        }
        return projectRepository.save(project);
    }

    public void delete(Long id) {
        projectRepository.deleteById(id);
    }
}
