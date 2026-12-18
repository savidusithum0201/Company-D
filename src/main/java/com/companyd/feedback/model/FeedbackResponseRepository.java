package com.companyd.feedback.repository;

import com.companyd.feedback.model.FeedbackResponse;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Database access for FeedbackResponse.
 * JpaRepository<FeedbackResponse, String>: the entity is FeedbackResponse
 * and its id (responseId) is a String.
 * Spring creates the implementation automatically, so we only write the interface.
 * Ready-made methods: save(), findById(), findAll(), deleteById(), count() ...
 */
public interface FeedbackResponseRepository extends JpaRepository<FeedbackResponse, String> {

    // Finds all responses submitted on a given date (Spring builds the query from the method name)
    List<FeedbackResponse> findByResponseDate(LocalDate responseDate);
}
