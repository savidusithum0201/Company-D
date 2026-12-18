package com.companyd.feedback.controller;

import com.companyd.feedback.model.Module;
import com.companyd.feedback.service.ModuleService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/admin/modules")
public class ModuleController {

    private final ModuleService moduleService;

    public ModuleController(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    @GetMapping
    public List<Module> getAllModules() {
        return moduleService.getAllModules();
    }

    @GetMapping("/{id}")
    public Module getModule(@PathVariable Long id) {
        return moduleService.getModuleById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Module addModule(@RequestBody Module module) {
        return moduleService.addModule(module);
    }

    @PutMapping("/{id}")
    public Module updateModule(
            @PathVariable Long id,
            @RequestBody Module module) {

        return moduleService.updateModule(id, module);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteModule(@PathVariable Long id) {
        moduleService.deleteModule(id);
    }
}