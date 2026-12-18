package com.companyd.feedback.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    // Admin Dashboard
    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    // Manage Modules
    @GetMapping("/modules")
    public String manageModules() {
        return "admin/modules";
    }

    // Manage Lecturers
    @GetMapping("/lecturers")
    public String manageLecturers() {
        return "admin/lecturers";
    }

    // Manage Feedback Sessions
    @GetMapping("/sessions")
    public String manageSessions() {
        return "admin/sessions";
    }

    // Manage Questions
    @GetMapping("/questions")
    public String manageQuestions() {
        return "admin/questions";
    }

    // View Reports
    @GetMapping("/reports")
    public String viewReports() {
        return "admin/reports";
    }
}
