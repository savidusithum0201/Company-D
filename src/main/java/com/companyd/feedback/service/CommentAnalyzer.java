package com.companyd.feedback.service;

import com.companyd.feedback.dto.CommentSummary;
import java.util.List;
import java.util.Map;

public class CommentAnalyzer {
    private final SentimentAnalyzer sentimentAnalyzer;
    private final KeywordFrequencyAnalyzer keywordAnalyzer;

    public CommentAnalyzer() {
        sentimentAnalyzer = new SentimentAnalyzer();
        keywordAnalyzer = new KeywordFrequencyAnalyzer();
    }

    public CommentSummary analyseComments(List<String> comments) {
        if (comments == null) {
            throw new IllegalArgumentException("Comments list cannot be null.");
        }

        int positive = 0;
        int negative = 0;
        int neutral = 0;

        for (String comment : comments) {
            String sentiment = sentimentAnalyzer.analyseSentiment(comment);
            if (sentiment.equals("POSITIVE")) {
                positive++;
            } else if (sentiment.equals("NEGATIVE")) {
                negative++;
            } else {
                neutral++;
            }
        }

        Map<String, Integer> keywords = keywordAnalyzer.countKeywords(comments);
        return new CommentSummary(positive, negative, neutral, keywords);
    }
}
