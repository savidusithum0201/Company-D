package com.companyd.feedback.dto;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CommentSummary {
    private final int positiveCount;
    private final int negativeCount;
    private final int neutralCount;
    private final Map<String, Integer> keywordFrequency;

    public CommentSummary(int positive, int negative, int neutral,
                          Map<String, Integer> keywords) {
        this.positiveCount = positive;
        this.negativeCount = negative;
        this.neutralCount = neutral;
        this.keywordFrequency = keywords == null
                ? new HashMap<>()
                : new HashMap<>(keywords);
    }

    public int getPositiveCount() {
        return positiveCount;
    }

    public int getNegativeCount() {
        return negativeCount;
    }

    public int getNeutralCount() {
        return neutralCount;
    }

    public Map<String, Integer> getKeywordFrequency() {
        return Collections.unmodifiableMap(new HashMap<>(keywordFrequency));
    }

    @Override
    public String toString() {
        return "Positive: " + positiveCount
                + ", Negative: " + negativeCount
                + ", Neutral: " + neutralCount
                + ", Keywords: " + keywordFrequency;
    }
}
