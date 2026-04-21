package com.example.Custmore.service;

import com.example.Custmore.entity.Severity;
import com.example.Custmore.repository.SeverityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeverityService {

    private final SeverityRepository severityRepository;

    public List<Severity> getAll() {
        return severityRepository.findAll();
    }

    public Severity getById(Long id) {
        return severityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Severity not found with id: " + id));
    }

    public Severity create(Severity severity) {
        return severityRepository.save(severity);
    }

    public Severity update(Long id, Severity request) {
        Severity severity = getById(id);
        severity.setLevelCode(request.getLevelCode());
        severity.setLabel(request.getLabel());
        return severityRepository.save(severity);
    }

    public void delete(Long id) {
        severityRepository.deleteById(id);
    }
}
