package com.companyd.feedback.service;

import com.companyd.feedback.model.Module;
import com.companyd.feedback.model.FeedbackSession;
import com.companyd.feedback.model.SessionStatus;
import com.companyd.feedback.repository.FeedbackSessionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class FeedbackSessionService {

    private final FeedbackSessionRepository sessionRepository;
    private final ModuleService moduleService;

    public FeedbackSessionService(
            FeedbackSessionRepository sessionRepository,
            ModuleService moduleService) {

        this.sessionRepository = sessionRepository;
        this.moduleService = moduleService;
    }

    // Create feedback session
    public FeedbackSession createSession(
            Long moduleId,
            String semester,
            int enrolledStudents,
            LocalDateTime openingDate,
            LocalDateTime closingDate) {

        validateSession(semester, enrolledStudents,
                        openingDate, closingDate);

        Module module = moduleService.getModuleById(moduleId);

        FeedbackSession session = new FeedbackSession(
                module,
                semester,
                enrolledStudents,
                openingDate,
                closingDate
        );

        return sessionRepository.save(session);
    }

    // Get all feedback sessions
    public List<FeedbackSession> getAllSessions() {

        List<FeedbackSession> sessions =
                sessionRepository.findAll();

        for (FeedbackSession session : sessions) {
            session.updateStatus();
        }

        return sessionRepository.saveAll(sessions);
    }

    // Get session by ID
    public FeedbackSession getSessionById(Long id) {

        FeedbackSession session = sessionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Feedback session not found"));

        session.updateStatus();

        return sessionRepository.save(session);
    }

    // Get currently open sessions
    public List<FeedbackSession> getOpenSessions() {

        return getAllSessions()
                .stream()
                .filter(session ->
                        session.getStatus() == SessionStatus.OPEN)
                .toList();
    }

    // Update feedback session
    public FeedbackSession updateSession(
            Long id,
            String semester,
            int enrolledStudents,
            LocalDateTime openingDate,
            LocalDateTime closingDate) {

        validateSession(semester, enrolledStudents,
                        openingDate, closingDate);

        FeedbackSession session = getSessionById(id);

        if (session.getStatus() == SessionStatus.CLOSED) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Closed sessions cannot be edited");
        }

        session.setSemester(semester);
        session.setEnrolledStudents(enrolledStudents);
        session.setOpeningDate(openingDate);
        session.setClosingDate(closingDate);

        session.updateStatus();

        return sessionRepository.save(session);
    }

    // Manually close session
    public FeedbackSession closeSession(Long id) {

        FeedbackSession session = getSessionById(id);

        session.closeSession();

        return sessionRepository.save(session);
    }

    // Validate session details
    private void validateSession(
            String semester,
            int enrolledStudents,
            LocalDateTime openingDate,
            LocalDateTime closingDate) {

        if (semester == null || semester.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Semester is required");
        }

        if (enrolledStudents <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid student count");
        }

        if (openingDate == null || closingDate == null
                || !closingDate.isAfter(openingDate)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid opening or closing date");
        }
    }
}