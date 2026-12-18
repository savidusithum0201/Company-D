package com.companyd.feedback.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * FeedbackResponse = one complete feedback form submitted by a student.
 * It contains one or more Answer objects (composition, multiplicity 1..*).
 * To keep feedback anonymous it does NOT store student name, student ID,
 * access code, IP address, device ID or the exact time (only the date).
 */
@Entity // This class is stored as a table in the database
public class FeedbackResponse {

    // Unique id of the response (created automatically as a UUID text)
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String responseId;

    // Only the date is stored (no time), to protect anonymity
    private LocalDate responseDate;

    // One FeedbackResponse has many Answers.
    // cascade = ALL: saving/deleting a response also saves/deletes its answers.
    // orphanRemoval = true: an answer removed from the list is deleted too.
    // The answers cannot live without their response (composition).
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "feedback_response_id")
    private List<Answer> answers = new ArrayList<>();

    // Empty constructor (required by JPA). Uses today's date.
    public FeedbackResponse() {
        this.responseDate = LocalDate.now();
    }

    // Constructor with a given date
    public FeedbackResponse(LocalDate responseDate) {
        this.responseDate = responseDate;
    }

    // Adds one answer to this response (method from the UML diagram)
    public void addAnswer(Answer answer) {
        answers.add(answer);
    }

    public String getResponseId() {
        return responseId;
    }

    public void setResponseId(String responseId) {
        this.responseId = responseId;
    }

    public LocalDate getResponseDate() {
        return responseDate;
    }

    public void setResponseDate(LocalDate responseDate) {
        this.responseDate = responseDate;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }
}
