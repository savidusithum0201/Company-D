package com.companyd.feedback.service;

import com.companyd.feedback.model.Report;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import java.util.Map;
/**
 * Creates a PDF preview of the feedback charts.
 */
public class ReportLayout {

public byte[] createReport(
        Report report,
        Map<String, Double> sectionScores,
        Map<String, Integer> distribution)
        throws Exception {

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        Document document =
                new Document(PageSize.A4, 40, 40, 35, 35);

        PdfWriter.getInstance(document, output);

        document.open();

        try {

            Font titleFont = new Font(
                    Font.HELVETICA,
                    20,
                    Font.BOLD,
                    new Color(25, 55, 100));

            Font headingFont = new Font(
                    Font.HELVETICA,
                    14,
                    Font.BOLD);

            Font normalFont = new Font(
                    Font.HELVETICA,
                    11,
                    Font.NORMAL);

            // Report title

            Paragraph title = new Paragraph(
                    "Student Feedback Report",
                    titleFont);

            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(5);

            document.add(title);

            Paragraph faculty = new Paragraph(
                    "SLIIT - Faculty of Engineering",
                    headingFont);

            faculty.setAlignment(Element.ALIGN_CENTER);
            faculty.setSpacingAfter(15);

            document.add(faculty);

            // Module information

            document.add(new Paragraph(
                    "Module Code: " + report.getModuleCode(),
                    normalFont));

            document.add(new Paragraph(
                    "Semester: " + report.getSemester(),
                    normalFont));

            document.add(new Paragraph(
                    "Lecturer Code: " + report.getLecturerCode(),
                    normalFont));

            document.add(new Paragraph(
                    "Report Date: " + LocalDate.now(),
                    normalFont));

            document.add(new Paragraph(
                    "Preview - Sample Data",
                    normalFont));

            // Create chart objects

            ChartGenerator generator = new ChartGenerator();

            JFreeChart barChart =
        generator.createBarChart(sectionScores);

JFreeChart pieChart =
        generator.createPieChart(distribution);

            // Add charts to the PDF

            addChart(document, barChart);
            addChart(document, pieChart);

        } finally {
            document.close();
        }

        return output.toByteArray();
    }

    private void addChart(Document document,
                          JFreeChart chart) throws Exception {

        ByteArrayOutputStream chartOutput =
                new ByteArrayOutputStream();

        ChartUtils.writeChartAsPNG(
                chartOutput, chart, 1000, 500);

        Image chartImage = Image.getInstance(
                chartOutput.toByteArray());

        chartImage.scaleToFit(480, 240);

        chartImage.setAlignment(Element.ALIGN_CENTER);

        chartImage.setSpacingBefore(15);

        document.add(chartImage);
    }
}