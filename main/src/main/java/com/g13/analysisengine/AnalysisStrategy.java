package com.g13.analysisengine;

import java.util.List;

    public interface AnalysisStrategy {

    AnalysisResult analyse(List<FeedbackResponse> responses);

}