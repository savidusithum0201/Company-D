package com.companyd.feedback.service;

import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import javax.swing.SwingUtilities;

public class ChartPreview {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ChartGenerator generator = new ChartGenerator();

JFreeChart chart = generator.createPieChart();

            ChartFrame frame =
                    new ChartFrame("Feedback Report", chart);

            frame.setSize(800, 500);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

        });
    }
}