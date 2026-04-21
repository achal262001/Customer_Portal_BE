package com.example.Custmore.service;

import com.example.Custmore.entity.Environment;
import com.example.Custmore.repository.EnvironmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnvironmentService {

    private final EnvironmentRepository environmentRepository;

    public List<Environment> getAll() {
        return environmentRepository.findAll();
    }

    public Environment getById(Long id) {
        return environmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Environment not found with id: " + id));
    }

    public Environment create(Environment environment) {
        return environmentRepository.save(environment);
    }

    public Environment update(Long id, Environment request) {
        Environment environment = getById(id);
        environment.setName(request.getName());
        return environmentRepository.save(environment);
    }

    public void delete(Long id) {
        environmentRepository.deleteById(id);
    }
}
