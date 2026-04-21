package com.example.Custmore.service;

import com.example.Custmore.dto.MilestoneRequest;
import com.example.Custmore.entity.Milestone;
import com.example.Custmore.entity.Project;
import com.example.Custmore.repository.MilestoneRepository;
import com.example.Custmore.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MilestoneService {

    private final MilestoneRepository milestoneRepository;
    private final ProjectRepository projectRepository;

    public List<Milestone> getByProject(Long projectId) {
        return milestoneRepository.findByProjectProjectId(projectId);
    }

    public List<Milestone> getPendingByProject(Long projectId) {
        return milestoneRepository.findByProjectProjectIdAndCompletedAtIsNull(projectId);
    }

    public Milestone getById(Long id) {
        return milestoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Milestone not found with id: " + id));
    }

    @Transactional
    public Milestone create(MilestoneRequest request) {
        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + request.getProjectId()));

        Milestone milestone = Milestone.builder()
                .project(project)
                .title(request.getTitle())
                .description(request.getDescription())
                .dueDate(request.getDueDate())
                .completedAt(request.getCompletedAt())
                .build();
        return milestoneRepository.save(milestone);
    }

    @Transactional
    public Milestone update(Long id, MilestoneRequest request) {
        Milestone milestone = getById(id);
        if (request.getTitle() != null) milestone.setTitle(request.getTitle());
        if (request.getDescription() != null) milestone.setDescription(request.getDescription());
        if (request.getDueDate() != null) milestone.setDueDate(request.getDueDate());
        if (request.getCompletedAt() != null) milestone.setCompletedAt(request.getCompletedAt());
        return milestoneRepository.save(milestone);
    }

    public void delete(Long id) {
        milestoneRepository.deleteById(id);
    }
}
