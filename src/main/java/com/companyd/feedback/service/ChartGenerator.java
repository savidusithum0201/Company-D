package com.companyd.feedback.service;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import java.util.Map;
public class ChartGenerator {

    public JFreeChart createBarChart() {

        DefaultCategoryDataset dataset =
                new DefaultCategoryDataset();

        dataset.addValue(4.5, "Average", "Teaching");
        dataset.addValue(4.2, "Average", "Content");
        dataset.addValue(3.8, "Average", "Resources");
        dataset.addValue(4.0, "Average", "Assessment");

        JFreeChart chart = ChartFactory.createBarChart(
                "Average Score per Section",
                "Section",
                "Average Score",
                dataset,
                PlotOrientation.VERTICAL,
                false,
                true,
                false
        );

        chart.getCategoryPlot()
             .getRangeAxis()
             .setRange(0, 5);

        return chart;
    }
    public JFreeChart createPieChart() {

    DefaultPieDataset<String> dataset =
            new DefaultPieDataset<>();

    dataset.setValue("Excellent (5)", 15);
    dataset.setValue("Good (4)", 8);
    dataset.setValue("Average (3)", 4);
    dataset.setValue("Poor (2)", 2);
    dataset.setValue("Very Poor (1)", 1);

    JFreeChart chart = ChartFactory.createPieChart(
            "Rating Distribution",
            dataset,
            true,
            true,
            false
    );

    return chart;
}
    public JFreeChart createBarChart(
        Map<String, Double> sectionScores) {

    DefaultCategoryDataset dataset =
            new DefaultCategoryDataset();

    for (Map.Entry<String, Double> entry
            : sectionScores.entrySet()) {

        dataset.addValue(
                entry.getValue(),
                "Average",
                entry.getKey()
        );
    }

    JFreeChart chart = ChartFactory.createBarChart(
            "Average Score per Section",
            "Section",
            "Average Score",
            dataset,
            PlotOrientation.VERTICAL,
            false,
            true,
            false
    );

    chart.getCategoryPlot()
         .getRangeAxis()
         .setRange(0, 5);

    return chart;
}
    public JFreeChart createPieChart(
        Map<String, Integer> distribution) {

    DefaultPieDataset<String> dataset =
            new DefaultPieDataset<>();

    dataset.setValue("Excellent (5)",
            distribution.getOrDefault("5", 0));

    dataset.setValue("Good (4)",
            distribution.getOrDefault("4", 0));

    dataset.setValue("Average (3)",
            distribution.getOrDefault("3", 0));

    dataset.setValue("Poor (2)",
            distribution.getOrDefault("2", 0));

    dataset.setValue("Very Poor (1)",
            distribution.getOrDefault("1", 0));

    return ChartFactory.createPieChart(
            "Rating Distribution",
            dataset,
            true,
            true,
            false
    );
}
}