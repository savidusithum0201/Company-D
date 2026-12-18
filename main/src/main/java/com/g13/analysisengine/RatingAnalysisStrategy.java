package com.g13.analysisengine;

import java.util.*;

public class RatingAnalysisStrategy implements AnalysisStrategy {

    @Override
    public AnalysisResult analyse(List<FeedbackResponse> responses) {

        AnalysisResult result = new AnalysisResult();

        Map<String, List<Double>> ratings = new HashMap<String, List<Double>>();

        for (FeedbackResponse response : responses) {

            if (response.getRating() != null) {

                String questionId = response.getQuestionId();

                if (!ratings.containsKey(questionId)) {
                    ratings.put(questionId, new ArrayList<Double>());
                }

                ratings.get(questionId).add(
                        response.getRating().doubleValue()
                );
            }
        }

        for (String questionId : ratings.keySet()) {

            QuestionStatistics statistics =
                    QuestionStatistics.fromRatings(ratings.get(questionId));

            result.addQuestionStatistics(questionId, statistics);
        }

        return result;
    }
}