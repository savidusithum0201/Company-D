package com.companyd.feedback.service;

import com.companyd.feedback.model.FeedbackSession;
import com.companyd.feedback.repository.FeedbackSessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FeedbackSessionService {

    private final FeedbackSessionRepository feedbackSessionRepository;

    // Constructor
    public FeedbackSessionService(FeedbackSessionRepository feedbackSessionRepository) {
        this.feedbackSessionRepository = feedbackSessionRepository;
    }

    // Get all feedback sessions
    public List<FeedbackSession> getAllSessions() {
        return feedbackSessionRepository.findAll();
    }

    // Get session by ID
    public Optional<FeedbackSession> getSessionById(Long id) {
        return feedbackSessionRepository.findById(id);
    }

    // Save a feedback session
    public FeedbackSession saveSession(FeedbackSession session) {
        return feedbackSessionRepository.save(session);
    }

    // Delete a feedback session
    public void deleteSession(Long id) {
        feedbackSessionRepository.deleteById(id);
    }
}
