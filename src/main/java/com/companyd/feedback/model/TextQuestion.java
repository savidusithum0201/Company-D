package com.companyd.feedback.model;

import jakarta.persistence.Entity;

@Entity
public class TextQuestion extends Question {

    private int maxLength;

    public TextQuestion() {
    }

    public TextQuestion(String questionText, int maxLength) {
        super(questionText);
        this.maxLength = maxLength;
    }

    public int getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(int maxLength) {
        this.maxLength = maxLength;
    }
}
