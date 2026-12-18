package com.g13.analysisengine;

import java.util.*;

public class QuestionStatistics {

    private int count;
    private double mean;
    private double median;
    private double mode;
    private double standardDeviation;

    private Map<String, Integer> distribution = new HashMap<>();

    // Calculate statistics for rating questions
    public static QuestionStatistics fromRatings(List<Double> values) {

        QuestionStatistics stats = new QuestionStatistics();

        if (values == null || values.isEmpty()) {
            return stats;
        }

        Collections.sort(values);

        stats.count = values.size();

        double sum = 0;

        for (double value : values) {
            sum += value;

            String key = String.valueOf((int) value);

            stats.distribution.put(
                    key,
                    stats.distribution.getOrDefault(key, 0) + 1
            );
        }

        // Calculate Mean
        stats.mean = sum / stats.count;

        // Calculate Median
        if (stats.count % 2 == 0) {
            stats.median = (
                    values.get(stats.count / 2 - 1)
                    + values.get(stats.count / 2)
            ) / 2.0;
        } else {
            stats.median = values.get(stats.count / 2);
        }

        // Calculate Mode
        int highestFrequency = 0;

        for (double value : values) {
            int frequency = Collections.frequency(values, value);

            if (frequency > highestFrequency) {
                highestFrequency = frequency;
                stats.mode = value;
            }
        }

        // Calculate Standard Deviation
        double variance = 0;

        for (double value : values) {
            variance += Math.pow(value - stats.mean, 2);
        }

        variance = variance / stats.count;

        stats.standardDeviation = Math.sqrt(variance);

        return stats;
    }

    // Getters
    public int getCount() {
        return count;
    }

    public double getMean() {
        return mean;
    }

    public double getMedian() {
        return median;
    }

    public double getMode() {
        return mode;
    }

    public double getStandardDeviation() {
        return standardDeviation;
    }

    public Map<String, Integer> getDistribution() {
        return distribution;
    }

    // Setters
    public void setCount(int count) {
        this.count = count;
    }

    public void setDistribution(Map<String, Integer> distribution) {
        this.distribution = distribution;
    }
}