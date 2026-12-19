package com.companyd.feedback.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import javax.imageio.ImageIO;

public class ReportGenerator {

    private static final Font TITLE =
            FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22);

    private static final Font HEADING =
            FontFactory.getFont(FontFactory.HELVETICA_BOLD, 15);

    private static final Font BODY =
            FontFactory.getFont(FontFactory.HELVETICA, 11);

    // Illustrative values. Replace with verified feedback counts.
    private static final int POSITIVE = 65;
    private static final int NEUTRAL = 27;
    private static final int NEGATIVE = 8;

    public static void main(String[] args) throws Exception {
        File folder = new File("target");
        if (!folder.exists() && !folder.mkdirs()) {
            throw new IllegalStateException("Could not create target folder");
        }

        String output = "target/Student_Feedback_Project_Report.pdf";
        Document doc = new Document(PageSize.A4, 50, 50, 50, 50);

        try (FileOutputStream stream = new FileOutputStream(output)) {
            PdfWriter.getInstance(doc, stream);
            doc.open();

            try {
                addCover(doc);

                section(doc, "1. Executive Summary",
                        "The Anonymous Student Feedback System is a Java-based "
                        + "project designed to collect and summarize student feedback "
                        + "while protecting student identities.");

                section(doc, "2. Introduction",
                        "The system provides a structured way to collect responses "
                        + "and present feedback in a report.");

                section(doc, "3. Project Objectives",
                        "Collect anonymous feedback, organize responses, summarize "
                        + "results and generate a PDF report.");

                section(doc, "4. System Overview",
                        "The system organizes questions, feedback sessions and "
                        + "responses. The reporting component presents the results.");

                section(doc, "5. Functional Requirements",
                        "The system should support feedback collection, response "
                        + "processing and report generation.");

                section(doc, "6. Non-Functional Requirements",
                        "The system should protect anonymity, remain usable and "
                        + "produce reliable output.");

                section(doc, "7. System Design",
                        "The design separates data handling, feedback processing "
                        + "and report generation.");

                section(doc, "8. Object-Oriented Programming Concepts",
                        "Encapsulation, abstraction, inheritance and polymorphism "
                        + "can be used to organize responsibilities and reuse code.");

                section(doc, "9. Database Design",
                        "The database should represent questions, feedback sessions "
                        + "and responses through appropriate relationships. "
                        + "Student identities should not be linked to individual responses.");

                section(doc, "10. Testing and Evaluation",
                        "Document the test plan, test cases, expected results, actual "
                        + "results and code coverage. Verified results have not yet "
                        + "been entered.");

                section(doc, "11. Team Roles and Responsibilities",
                        "Record each team member's responsibilities and contributions "
                        + "using the team's verified project records.");

                section(doc, "12. Development Process",
                        "Document the development stages, including planning, "
                        + "implementation, testing and integration.");

                section(doc, "13. Challenges and Solutions",
                        "Record the challenges encountered and the solutions "
                        + "implemented by the team.");

                doc.newPage();
                heading(doc, "14. Feedback Pie Chart");
                addPieChart(doc);

                section(doc, "15. Conclusion",
                        "The project brings together feedback collection, data "
                        + "organization and PDF reporting.");

                section(doc, "16. References",
                        "Add the references and supporting documents used by the team.");

            } finally {
                doc.close();
            }
        }

        System.out.println("PDF generated: " + output);
    }

    private static void addCover(Document doc) throws DocumentException {
        Paragraph title = new Paragraph(
                "Anonymous Student Feedback System", TITLE);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingBefore(140);
        title.setSpacingAfter(20);
        doc.add(title);

        Paragraph subtitle = new Paragraph("Semester Project Report", BODY);
        subtitle.setAlignment(Element.ALIGN_CENTER);
        doc.add(subtitle);

        Paragraph date = new Paragraph("Generated: " + LocalDate.now(), BODY);
        date.setAlignment(Element.ALIGN_CENTER);
        date.setSpacingBefore(20);
        doc.add(date);

        doc.newPage();
    }

    private static void heading(Document doc, String text)
            throws DocumentException {
        Paragraph p = new Paragraph(text, HEADING);
        p.setSpacingBefore(14);
        p.setSpacingAfter(8);
        doc.add(p);
    }

    private static void section(Document doc, String title, String text)
            throws DocumentException {
        heading(doc, title);
        Paragraph p = new Paragraph(text, BODY);
        p.setSpacingAfter(10);
        doc.add(p);
    }

    private static void addPieChart(Document doc) throws Exception {
        int total = POSITIVE + NEUTRAL + NEGATIVE;
        if (total <= 0 || POSITIVE < 0 || NEUTRAL < 0 || NEGATIVE < 0) {
            throw new IllegalArgumentException("Invalid feedback counts");
        }

        int width = 700;
        int height = 400;

        BufferedImage chart = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = chart.createGraphics();

        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g.setColor(Color.WHITE);
            g.fillRect(0, 0, width, height);

            String[] labels = {"Positive", "Neutral", "Negative"};
            int[] values = {POSITIVE, NEUTRAL, NEGATIVE};
            Color[] colors = {
                    new Color(46, 204, 113),
                    new Color(241, 196, 15),
                    new Color(231, 76, 60)
            };

            int startAngle = 90;
            int cumulativeAngle = 0;

            for (int i = 0; i < values.length; i++) {
                cumulativeAngle += values[i];
                int endAngle = (int) Math.round(
                        360.0 * cumulativeAngle / total);
                int arc = endAngle - (90 - startAngle);

                g.setColor(colors[i]);
                g.fillArc(35, 35, 320, 320, startAngle, -arc);
                startAngle -= arc;
            }

            g.setFont(new java.awt.Font("SansSerif",
                    java.awt.Font.BOLD, 20));

            for (int i = 0; i < labels.length; i++) {
                int y = 100 + i * 65;
                double percent = 100.0 * values[i] / total;

                g.setColor(colors[i]);
                g.fillRect(390, y - 18, 24, 24);

                g.setColor(Color.BLACK);
                g.drawString(String.format(
                        "%s: %d (%.1f%%)",
                        labels[i], values[i], percent), 425, y);
            }
        } finally {
            g.dispose();
        }

        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        if (!ImageIO.write(chart, "png", bytes)) {
            throw new IllegalStateException("PNG encoder unavailable");
        }

        Image image = Image.getInstance(bytes.toByteArray());
        image.scaleToFit(480, 300);
        image.setAlignment(Element.ALIGN_CENTER);
        doc.add(image);

        Paragraph caption = new Paragraph(
                "Illustrative feedback counts. Replace with verified results.",
                BODY);
        caption.setAlignment(Element.ALIGN_CENTER);
        doc.add(caption);
    }
}
