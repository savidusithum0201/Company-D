package com.companyd.feedback.service;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.ChartUtils;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.category.DefaultCategoryDataset;

import java.io.ByteArrayOutputStream;

public class ChartGenerator {

    public byte[] generateFeedbackPieChart() throws Exception {

        DefaultPieDataset<String> dataset =
                new DefaultPieDataset<>();

        dataset.setValue("Positive", 65);
        dataset.setValue("Neutral", 25);
        dataset.setValue("Negative", 10);

        JFreeChart chart = ChartFactory.createPieChart(
                "Student Feedback Overview",
                dataset,
                true,
                true,
                false
        );

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        ChartUtils.writeChartAsPNG(
                output, chart, 600, 400
        );

        return output.toByteArray();
    }

    public byte[] generateFeedbackBarChart() throws Exception {

        DefaultCategoryDataset dataset =
                new DefaultCategoryDataset();

        dataset.addValue(45, "Responses", "Question 1");
        dataset.addValue(35, "Responses", "Question 2");
        dataset.addValue(50, "Responses", "Question 3");
        dataset.addValue(30, "Responses", "Question 4");

        JFreeChart chart = ChartFactory.createBarChart(
                "Feedback by Question",
                "Questions",
                "Number of Responses",
                dataset
        );

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        ChartUtils.writeChartAsPNG(
                output, chart, 600, 400
        );

        return output.toByteArray();
    }
}
