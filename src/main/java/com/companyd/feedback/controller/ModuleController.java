package com.companyd.feedback.controller;

import com.companyd.feedback.model.Module;
import com.companyd.feedback.service.ModuleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/modules")
public class ModuleController {

    private final ModuleService moduleService;

    // Constructor
    public ModuleController(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    // Display all modules
    @GetMapping
    public String getAllModules(Model model) {
        model.addAttribute("modules", moduleService.getAllModules());
        return "modules";
    }

    // Display module creation form
    @GetMapping("/add")
    public String showAddModuleForm(Model model) {
        model.addAttribute("module", new Module());
        return "add-module";
    }

    // Save a new module
    @PostMapping("/save")
    public String saveModule(@ModelAttribute Module module) {
        moduleService.saveModule(module);
        return "redirect:/modules";
    }

    // Delete a module
    @GetMapping("/delete/{id}")
    public String deleteModule(@PathVariable Long id) {
        moduleService.deleteModule(id);
        return "redirect:/modules";
    }
}
