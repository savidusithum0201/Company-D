package com.companyd.feedback.service;

import com.companyd.feedback.model.Report;
import com.lowagie.text.pdf.PdfReader;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReportLayoutTest {

    @Test
    public void testGeneratePDF() throws Exception {

        Report report = new Report(
                "EC2493",
                "Semester1",
                "LIC01"
        );

        ReportLayout layout = new ReportLayout();

        byte[] pdfData = layout.createReport(report);

        Path folder = Path.of("target", "Reports");

        ReportStorage storage =
                new ReportStorage(folder);

        Path savedFile =
                storage.saveReport(report, pdfData);

        assertTrue(Files.exists(savedFile));

        assertTrue(Files.size(savedFile) > 0);

        PdfReader reader = new PdfReader(
                Files.readAllBytes(savedFile));

        try {
            assertTrue(reader.getNumberOfPages() > 0);
        } finally {
            reader.close();
        }

        System.out.println("PDF generated successfully!");

        System.out.println("File Location:");

        System.out.println(savedFile.toAbsolutePath());
    }
}