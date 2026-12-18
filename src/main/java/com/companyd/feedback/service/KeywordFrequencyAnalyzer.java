package com.companyd.feedback.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KeywordFrequencyAnalyzer {
    public Map<String, Integer> countKeywords(List<String> comments) {
        Map<String, Integer> wordCount = new HashMap<>();

        if (comments == null) {
            throw new IllegalArgumentException("Comments list cannot be null.");
        }

        for (String comment : comments) {
            if (comment == null || comment.trim().isEmpty()) {
                continue;
            }

            String[] words = comment.toLowerCase().split("\\W+");
            for (String word : words) {
                if (word.length() > 2) {
                    wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                }
            }
        }
        return wordCount;
    }
}
