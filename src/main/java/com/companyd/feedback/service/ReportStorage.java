package com.companyd.feedback.service;

import com.companyd.feedback.model.Report;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Manages PDF report naming and storage.
 */
public class ReportStorage {

    private final Path reportFolder;

    public ReportStorage(Path reportFolder) {
        this.reportFolder = reportFolder;
    }

    private String safeName(String value) {
        return value.replaceAll("[^a-zA-Z0-9_-]", "_");
    }

    public String generateFileName(Report report) {

        String date = LocalDate.now().toString();

        String id = UUID.randomUUID()
                .toString().substring(0, 8);

        return safeName(report.getModuleCode()) + "_"
                + safeName(report.getSemester()) + "_"
                + safeName(report.getLecturerCode()) + "_"
                + date + "_"
                + id + ".pdf";
    }

    public Path saveReport(Report report, byte[] pdfData)
            throws IOException {

        if (pdfData == null || pdfData.length == 0) {
            throw new IllegalArgumentException(
                    "PDF data cannot be empty");
        }

        Files.createDirectories(reportFolder);

        String fileName = generateFileName(report);

        Path filePath = reportFolder.resolve(fileName);

        Files.write(filePath, pdfData,
                StandardOpenOption.CREATE_NEW);

        report.setFilePath(
                filePath.toAbsolutePath().toString());

        return filePath;
    }
}