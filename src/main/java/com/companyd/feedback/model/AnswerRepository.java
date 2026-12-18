package com.companyd.feedback.repository;

import com.companyd.feedback.model.Answer;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Database access for Answer.
 * JpaRepository<Answer, Long>: the entity is Answer and its id (answerId) is a Long.
 * Spring creates the implementation automatically.
 */
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    // Finds all answers given to one question (useful later when analysing a question)
    List<Answer> findByQuestionId(String questionId);
}
