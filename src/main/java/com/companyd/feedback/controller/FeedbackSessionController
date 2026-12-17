package com.companyd.feedback.controller;

import com.companyd.feedback.model.FeedbackSession;
import com.companyd.feedback.service.FeedbackSessionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sessions")
public class FeedbackSessionController {

    private final FeedbackSessionService feedbackSessionService;

    // Constructor
    public FeedbackSessionController(FeedbackSessionService feedbackSessionService) {
        this.feedbackSessionService = feedbackSessionService;
    }

    // Display all feedback sessions
    @GetMapping
    public String getAllSessions(Model model) {
        model.addAttribute("sessions", feedbackSessionService.getAllSessions());
        return "sessions";
    }

    // Display session creation form
    @GetMapping("/add")
    public String showAddSessionForm(Model model) {
        model.addAttribute("session", new FeedbackSession());
        return "add-session";
    }

    // Save a feedback session
    @PostMapping("/save")
    public String saveSession(@ModelAttribute FeedbackSession session) {
        feedbackSessionService.saveSession(session);
        return "redirect:/sessions";
    }

    // Delete a feedback session
    @GetMapping("/delete/{id}")
    public String deleteSession(@PathVariable Long id) {
        feedbackSessionService.deleteSession(id);
        return "redirect:/sessions";
    }
}
