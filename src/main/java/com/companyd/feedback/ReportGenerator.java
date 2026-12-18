package com.companyd.feedback;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.io.FileOutputStream;

public class ReportGenerator {

    public static void generateReport() {

        try {
            Document document = new Document();

            PdfWriter.getInstance(
                document,
                new FileOutputStream("ProjectReport.pdf")
            );

            document.open();

            Font titleFont = new Font(
                Font.HELVETICA,
                20,
                Font.BOLD
            );

            Paragraph title = new Paragraph(
                "PROJECT REPORT", titleFont
            );

            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph("\n"));
            document.add(new Paragraph("Project Name: My Project"));
            document.add(new Paragraph("Student Name: Student"));
            document.add(new Paragraph("\n"));

            document.add(new Paragraph(
                "This report contains the project results."
            ));

            document.close();

            System.out.println("PDF generated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
