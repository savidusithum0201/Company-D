package com.companyd.feedback.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.AssertTrue;

import java.util.List;

public class FeedbackSubmissionDTO {

    @NotNull(message = "Feedback session is required")
    private Long sessionId;

    @NotEmpty(message = "At least one answer is required")
    @Valid
    private List<AnswerDTO> answers;

    public FeedbackSubmissionDTO() {
    }

    public FeedbackSubmissionDTO(Long sessionId, List<AnswerDTO> answers) {
        this.sessionId = sessionId;
        this.answers = answers;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public List<AnswerDTO> getAnswers() {
        return answers;
    }

    public void setAnswers(List<AnswerDTO> answers) {
        this.answers = answers;
    }

    public static class AnswerDTO {

        @NotNull(message = "Question ID is required")
        private Long questionId;

        private Integer ratingValue;

        private String textAnswer;

        public AnswerDTO() {
        }

        public AnswerDTO(Long questionId, Integer ratingValue, String textAnswer) {
            this.questionId = questionId;
            this.ratingValue = ratingValue;
            this.textAnswer = textAnswer;
        }

        public Long getQuestionId() {
            return questionId;
        }

        public void setQuestionId(Long questionId) {
            this.questionId = questionId;
        }

        public Integer getRatingValue() {
            return ratingValue;
        }

        public void setRatingValue(Integer ratingValue) {
            this.ratingValue = ratingValue;
        }

        public String getTextAnswer() {
            return textAnswer;
        }

        public void setTextAnswer(String textAnswer) {
            this.textAnswer = textAnswer;
        }

        @AssertTrue(message = "Provide either a rating or a text answer, not both")
        public boolean isValidAnswer() {

            boolean hasRating = ratingValue != null;
            boolean hasText = textAnswer != null && !textAnswer.isBlank();

            if (hasRating && (ratingValue < 1 || ratingValue > 5)) {
                return false;
            }

            return hasRating != hasText;
        }
    }
}
