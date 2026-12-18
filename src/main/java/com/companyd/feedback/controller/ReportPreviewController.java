package com.companyd.feedback.controller;

import com.companyd.feedback.exception.AuthenticationException;
import com.companyd.feedback.exception.ReportNotApprovedException;
import com.companyd.feedback.model.LecturerInCharge;
import com.companyd.feedback.model.Report;
import com.companyd.feedback.model.StaffUser;
import com.companyd.feedback.repository.ReportRepository;
import com.companyd.feedback.repository.StaffUserRepository;
import com.companyd.feedback.service.ReportWorkflowService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ReportPreviewController {

    private final ReportWorkflowService workflow;
    private final ReportRepository reports;
    private final StaffUserRepository staff;

    @Value("${feedback.reports-directory:reports}")
    private String reportDirectory;

    public ReportPreviewController(
            ReportWorkflowService workflow,
            ReportRepository reports,
            StaffUserRepository staff) {

        this.workflow = workflow;
        this.reports = reports;
        this.staff = staff;
    }

    @GetMapping("/dean/reports/{id}/pdf")
    public ResponseEntity<Resource> deanPreview(
            @PathVariable String id, Authentication auth)
            throws AuthenticationException {

        for (Report report : workflow.getPendingReports(auth)) {

            if (report.getReportId().equals(id)) {
                return openPdf(report.getFilePath());
            }
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/lecturer/reports/{id}/pdf")
    public ResponseEntity<Resource> lecturerPreview(
            @PathVariable String id, Authentication auth) {

        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(403).build();
        }

        StaffUser user = staff.findByEmail(auth.getName())
                .orElse(null);

        if (!(user instanceof LecturerInCharge)) {
            return ResponseEntity.status(403).build();
        }

        Report report = reports.findById(id).orElse(null);

        if (report == null) {
            return ResponseEntity.notFound().build();
        }

        try {
            LecturerInCharge lic = (LecturerInCharge) user;

            return openPdf(lic.viewApprovedReport(report));

        } catch (AuthenticationException |
                 ReportNotApprovedException e) {

            return ResponseEntity.status(403).build();
        }
    }

    private ResponseEntity<Resource> openPdf(String filePath) {

        try {
            Path root = Path.of(reportDirectory).toRealPath();
            Path file = Path.of(filePath).toRealPath();

            if (!file.startsWith(root)
                    || !Files.isRegularFile(file)
                    || !file.toString().toLowerCase().endsWith(".pdf")) {

                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header("Content-Disposition", "inline")
                    .header("Cache-Control", "no-store")
                    .body(new FileSystemResource(file));

        } catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }
}