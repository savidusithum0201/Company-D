package com.companyd.feedback.service;

import com.companyd.feedback.model.Module;
import com.companyd.feedback.repository.ModuleRepository;
import com.companyd.feedback.repository.FeedbackSessionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
@Transactional
public class ModuleService {

    private final ModuleRepository moduleRepository;
    private final FeedbackSessionRepository sessionRepository;

    public ModuleService(ModuleRepository moduleRepository,
                         FeedbackSessionRepository sessionRepository) {

        this.moduleRepository = moduleRepository;
        this.sessionRepository = sessionRepository;
    }

    // Get all modules
    public List<Module> getAllModules() {
        return moduleRepository.findAll();
    }

    // Get module by ID
    public Module getModuleById(Long id) {

        return moduleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Module not found"));
    }

    // Add a new module
    public Module addModule(Module module) {

        validateModule(module);

        if (moduleRepository.existsByModuleCode(
                module.getModuleCode())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Module code already exists");
        }

        module.setModuleId(null);

        return moduleRepository.save(module);
    }

    // Update existing module
    public Module updateModule(Long id, Module details) {

        validateModule(details);

        Module module = getModuleById(id);

        moduleRepository.findByModuleCode(details.getModuleCode())
                .filter(existing -> !existing.getModuleId().equals(id))
                .ifPresent(existing -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Module code already exists");
                });

        module.setModuleCode(details.getModuleCode());
        module.setModuleName(details.getModuleName());
        module.setLevel(details.getLevel());
        module.setLicName(details.getLicName());
        module.setLicEmail(details.getLicEmail());

        return moduleRepository.save(module);
    }

    // Delete module
    public void deleteModule(Long id) {

        Module module = getModuleById(id);

        if (sessionRepository.existsByModule_ModuleId(id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Module contains feedback sessions");
        }

        moduleRepository.delete(module);
    }

    // Validate module details
    private void validateModule(Module module) {

        if (module.getModuleCode() == null
                || module.getModuleCode().isBlank()
                || module.getModuleName() == null
                || module.getModuleName().isBlank()
                || module.getLevel() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid module details");
        }
    }
}