package com.companyd.feedback.service;

import java.util.Arrays;
import java.util.List;

public class SentimentAnalyzer {
    private final List<String> positiveWords = Arrays.asList(
            "good", "great", "excellent", "helpful",
            "clear", "best", "interesting"
    );

    private final List<String> negativeWords = Arrays.asList(
            "bad", "poor", "difficult", "boring",
            "unclear", "worst", "slow"
    );

    public String analyseSentiment(String comment) {
        if (comment == null || comment.trim().isEmpty()) {
            return "NEUTRAL";
        }

        String text = comment.toLowerCase();
        int positiveCount = 0;
        int negativeCount = 0;

        for (String word : positiveWords) {
            if (text.contains(word)) {
                positiveCount++;
            }
        }
        for (String word : negativeWords) {
            if (text.contains(word)) {
                negativeCount++;
            }
        }

        if (positiveCount > negativeCount) {
            return "POSITIVE";
        } else if (negativeCount > positiveCount) {
            return "NEGATIVE";
        } else {
            return "NEUTRAL";
        }
    }
}
