package com.companyd.feedback.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Answer = one answer given to one question.
 * Many Answer objects belong to one FeedbackResponse (1..*).
 * No student name or student ID is stored, so the feedback stays anonymous.
 */
@Entity // This class is stored as a table in the database
public class Answer {

    // Database id (JPA needs every entity to have an id; the database creates it)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long answerId;

    // The id of the question that was answered (the Question class is written by another member)
    private String questionId;

    // The answer text/number. Column is named "answer_value" to avoid clashing with the SQL word "value".
    @Column(name = "answer_value")
    private String value;

    // Empty constructor (required by JPA)
    public Answer() {
    }

    // Simple constructor to create an answer quickly
    public Answer(String questionId, String value) {
        this.questionId = questionId;
        this.value = value;
    }

    public Long getAnswerId() {
        return answerId;
    }

    public void setAnswerId(Long answerId) {
        this.answerId = answerId;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
