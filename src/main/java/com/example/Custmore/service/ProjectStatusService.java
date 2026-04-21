package com.example.Custmore.service;

import com.example.Custmore.entity.ProjectStatus;
import com.example.Custmore.repository.ProjectStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectStatusService {

    private final ProjectStatusRepository projectStatusRepository;

    public List<ProjectStatus> getAll() {
        return projectStatusRepository.findAll();
    }

    public ProjectStatus getById(Long id) {
        return projectStatusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ProjectStatus not found with id: " + id));
    }

    public ProjectStatus create(ProjectStatus status) {
        return projectStatusRepository.save(status);
    }

    public ProjectStatus update(Long id, ProjectStatus request) {
        ProjectStatus status = getById(id);
        status.setName(request.getName());
        return projectStatusRepository.save(status);
    }

    public void delete(Long id) {
        projectStatusRepository.deleteById(id);
    }
}
