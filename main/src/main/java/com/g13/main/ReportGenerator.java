package com.g13.main;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Element;
import com.lowagie.text.pdf.PdfWriter;

import java.io.FileOutputStream;

public class ReportGenerator {

    public static void generateReport() {

        Document document = new Document();

        try {

            PdfWriter.getInstance(
                document,
                new FileOutputStream("Student_Feedback_Report.pdf")
            );

            document.open();

            // Report Title
            Font titleFont = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD, 20
            );

            Paragraph title = new Paragraph(
                "ANONYMOUS STUDENT FEEDBACK REPORT",
                titleFont
            );

            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph("\n"));

            // Introduction
            document.add(new Paragraph(
                "1. Introduction",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)
            ));

            document.add(new Paragraph(
                "This report presents the feedback collected through "
                + "the Anonymous Student Feedback System. "
                + "The system allows students to provide feedback "
                + "on academic modules and lecturers anonymously."
            ));

            document.add(new Paragraph("\n"));

            // Feedback Summary
            document.add(new Paragraph(
                "2. Feedback Summary",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)
            ));

            document.add(new Paragraph("Total Responses: 50"));
            document.add(new Paragraph("Average Rating: 4.2 / 5"));

            document.add(new Paragraph("\n"));

            // Conclusion
            document.add(new Paragraph(
                "3. Conclusion",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)
            ));

            document.add(new Paragraph(
                "The collected feedback provides useful information "
                + "for evaluating teaching quality and identifying "
                + "areas for academic improvement."
            ));

            document.close();

            System.out.println(
                "PDF report generated successfully!"
            );

        } catch (Exception e) {

            System.out.println(
                "Error generating PDF: " + e.getMessage()
            );

            if (document.isOpen()) {
                document.close();
            }
        }
    }
}
