package com.companyd.feedback.service;

import com.companyd.feedback.model.Module;
import com.companyd.feedback.repository.ModuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ModuleService {

    private final ModuleRepository moduleRepository;

    // Constructor
    public ModuleService(ModuleRepository moduleRepository) {
        this.moduleRepository = moduleRepository;
    }

    // Get all modules
    public List<Module> getAllModules() {
        return moduleRepository.findAll();
    }

    // Get module by ID
    public Optional<Module> getModuleById(Long id) {
        return moduleRepository.findById(id);
    }

    // Add or update a module
    public Module saveModule(Module module) {
        return moduleRepository.save(module);
    }

    // Delete a module
    public void deleteModule(Long id) {
        moduleRepository.deleteById(id);
    }
}
