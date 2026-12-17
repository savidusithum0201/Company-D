 package com.g13.analysisengine;

import java.util.*;

public class MultipleChoiceAnalysisStrategy implements AnalysisStrategy {

    @Override
    public AnalysisResult analyse(List<FeedbackResponse> responses) {

        AnalysisResult result = new AnalysisResult();

        Map<String, Map<String, Integer>> distributions = new HashMap<>();

        for (FeedbackResponse response : responses) {

            if (response.getSelectedOption() != null) {

                distributions.computeIfAbsent(
                        response.getQuestionId(),
                        k -> new HashMap<>()
                );

                Map<String, Integer> options =
                        distributions.get(response.getQuestionId());

                options.put(
                        response.getSelectedOption(),
                        options.getOrDefault(response.getSelectedOption(), 0) + 1
                );
            }
        }

        for (String questionId : distributions.keySet()) {

            QuestionStatistics statistics = new QuestionStatistics();

            Map<String, Integer> distribution =
                    distributions.get(questionId);

            int count = 0;

            for (int value : distribution.values()) {
                count += value;
            }

            statistics.setCount(count);
            statistics.setDistribution(distribution);

            result.addQuestionStatistics(questionId, statistics);
        }

        return result;
    }
}