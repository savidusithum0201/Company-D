package com.companyd.feedback.service;

import com.companyd.feedback.model.Report;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

public class ReportStorageTest {

    @TempDir
    Path tempFolder;

    @Test
    public void testSaveReport() throws Exception {

        Report report = new Report(
                "EC2493", "Semester1", "LIC01");

        Path folder = tempFolder.resolve("Reports");

        ReportStorage storage =
                new ReportStorage(folder);

        byte[] sampleData = {10, 20, 30, 40};

        Path savedFile =
                storage.saveReport(report, sampleData);

        assertTrue(Files.exists(savedFile));

        assertTrue(Files.isDirectory(folder));

        assertArrayEquals(sampleData,
                Files.readAllBytes(savedFile));

        assertEquals(savedFile.toAbsolutePath().toString(),
                report.getFilePath());

        System.out.println("Report saved successfully");
        System.out.println(savedFile);
    }

    @Test
    public void testFileName() {

        Report report = new Report(
                "EC2493", "Semester1", "LIC01");

        ReportStorage storage =
                new ReportStorage(tempFolder);

        String fileName =
                storage.generateFileName(report);

        assertTrue(fileName.startsWith(
                "EC2493_Semester1_LIC01_"));

        assertTrue(fileName.endsWith(".pdf"));

        System.out.println(fileName);
    }

    @Test
    public void testEmptyData() {

        Report report = new Report(
                "EC2493", "Semester1", "LIC01");

        ReportStorage storage =
                new ReportStorage(tempFolder);

        assertThrows(IllegalArgumentException.class,
                () -> storage.saveReport(
                        report, new byte[0]));
    }
}