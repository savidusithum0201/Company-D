package com.companyd.feedback.controller;

import com.companyd.feedback.dto.FeedbackSessionDTO;
import com.companyd.feedback.model.FeedbackSession;
import com.companyd.feedback.service.FeedbackSessionService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/admin/sessions")
public class FeedbackSessionController {

    private final FeedbackSessionService sessionService;

    public FeedbackSessionController(
            FeedbackSessionService sessionService) {

        this.sessionService = sessionService;
    }

    @GetMapping
    public List<FeedbackSession> getAllSessions() {
        return sessionService.getAllSessions();
    }

    @GetMapping("/{id}")
    public FeedbackSession getSession(@PathVariable Long id) {
        return sessionService.getSessionById(id);
    }

    @GetMapping("/open")
    public List<FeedbackSession> getOpenSessions() {
        return sessionService.getOpenSessions();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FeedbackSession createSession(
            @RequestBody FeedbackSessionDTO dto) {

        if (dto.getModuleId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Module ID is required");
        }

        return sessionService.createSession(
                dto.getModuleId(),
                dto.getSemester(),
                dto.getEnrolledStudents(),
                dto.getOpeningDate(),
                dto.getClosingDate()
        );
    }

    @PutMapping("/{id}")
    public FeedbackSession updateSession(
            @PathVariable Long id,
            @RequestBody FeedbackSessionDTO dto) {

        return sessionService.updateSession(
                id,
                dto.getSemester(),
                dto.getEnrolledStudents(),
                dto.getOpeningDate(),
                dto.getClosingDate()
        );
    }

    @PatchMapping("/{id}/close")
    public FeedbackSession closeSession(
            @PathVariable Long id) {

        return sessionService.closeSession(id);
    }
}