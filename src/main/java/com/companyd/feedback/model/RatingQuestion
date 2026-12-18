package com.companyd.feedback.model;

import jakarta.persistence.Entity;

@Entity
public class RatingQuestion extends Question {

    private int minRating;
    private int maxRating;

    public RatingQuestion() {
    }

    public RatingQuestion(String questionText, int minRating, int maxRating) {
        super(questionText);
        this.minRating = minRating;
        this.maxRating = maxRating;
    }

    public int getMinRating() {
        return minRating;
    }

    public void setMinRating(int minRating) {
        this.minRating = minRating;
    }

    public int getMaxRating() {
        return maxRating;
    }

    public void setMaxRating(int maxRating) {
        this.maxRating = maxRating;
    }
}
