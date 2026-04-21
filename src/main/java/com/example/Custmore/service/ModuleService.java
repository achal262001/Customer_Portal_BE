package com.example.Custmore.service;

import com.example.Custmore.entity.Module;
import com.example.Custmore.repository.ModuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModuleService {

    private final ModuleRepository moduleRepository;

    public List<Module> getAll() {
        return moduleRepository.findAll();
    }

    public Module getById(Long id) {
        return moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Module not found with id: " + id));
    }

    public Module create(Module module) {
        return moduleRepository.save(module);
    }

    public Module update(Long id, Module request) {
        Module module = getById(id);
        module.setName(request.getName());
        return moduleRepository.save(module);
    }

    public void delete(Long id) {
        moduleRepository.deleteById(id);
    }
}
