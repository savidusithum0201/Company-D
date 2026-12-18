package com.g13.analysisengine;

public class FeedbackResponse {

    private String questionId;
    private Integer rating;
    private String selectedOption;

    public FeedbackResponse(String questionId, Integer rating,
            String selectedOption) {

        this.questionId = questionId;
        this.rating = rating;
        this.selectedOption = selectedOption;
    }

    public String getQuestionId() {
        return questionId;
    }

    public Integer getRating() {
        return rating;
    }

    public String getSelectedOption() {
        return selectedOption;
    }
}