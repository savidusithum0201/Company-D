package com.companyd.feedback.repository;

import com.companyd.feedback.model.FeedbackSession;
import com.companyd.feedback.model.SessionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeedbackSessionRepository
        extends JpaRepository<FeedbackSession, Long> {

    List<FeedbackSession> findByModule_ModuleId(Long moduleId);

    List<FeedbackSession> findByStatus(SessionStatus status);

    List<FeedbackSession> findBySemester(String semester);

    boolean existsByModule_ModuleId(Long moduleId);
}