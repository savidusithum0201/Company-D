package com.g13.analysisengine;

import java.util.HashMap;
import java.util.Map;

public class AnalysisResult {

    private Map<String, QuestionStatistics> questionStatistics = new HashMap<>();

    private Map<String, Double> sectionScores = new HashMap<>();

    private double overallScore;
    private double responseRate;

    // Add question statistics
    public void addQuestionStatistics(String questionId, QuestionStatistics statistics) {
        questionStatistics.put(questionId, statistics);
    }

    // Get question statistics
    public Map<String, QuestionStatistics> getQuestionStatistics() {
        return questionStatistics;
    }

    // Get section scores
    public Map<String, Double> getSectionScores() {
        return sectionScores;
    }

    // Set section score
    public void setSectionScore(String sectionName, double score) {
        sectionScores.put(sectionName, score);
    }

    // Get and set overall score
    public double getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(double overallScore) {
        this.overallScore = overallScore;
    }

    // Get and set response rate
    public double getResponseRate() {
        return responseRate;
    }

    public void setResponseRate(double responseRate) {
        this.responseRate = responseRate;
    }
}