package com.companyd.feedback.repository;

import com.companyd.feedback.model.FeedbackSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackSessionRepository extends JpaRepository<FeedbackSession, Long> {
}
