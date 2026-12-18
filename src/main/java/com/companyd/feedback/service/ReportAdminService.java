package com.companyd.feedback.service;

import com.companyd.feedback.exception.AuthenticationException;
import com.companyd.feedback.model.Administrator;
import com.companyd.feedback.model.LecturerInCharge;
import com.companyd.feedback.model.Report;
import com.companyd.feedback.model.ReportStatus;
import com.companyd.feedback.model.StaffUser;
import com.companyd.feedback.repository.ReportRepository;
import com.companyd.feedback.repository.StaffUserRepository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReportAdminService {

    private final ReportRepository reports;
    private final StaffUserRepository staff;

    @Value("${feedback.reports-directory:reports}")
    private String reportDirectory;

    public ReportAdminService(
            ReportRepository reports,
            StaffUserRepository staff) {

        this.reports = reports;
        this.staff = staff;
    }

    @Transactional
    public Report registerGeneratedReport(
            String reportId, String filePath, Long licId) {

        if (reports.existsById(reportId)) {
            throw new IllegalArgumentException("Report already exists.");
        }

        if (!(staff.findById(licId).orElse(null)
                instanceof LecturerInCharge)) {

            throw new IllegalArgumentException("Invalid lecturer.");
        }

        Report report = new Report(
                reportId, validatePdf(filePath), licId);

        return reports.save(report);
    }

    public List<Report> getReports(Authentication auth)
            throws AuthenticationException {

        findAdmin(auth);

        List<Report> result = new ArrayList<>();

        result.addAll(reports.findByStatus(ReportStatus.DRAFT));
        result.addAll(reports.findByStatus(ReportStatus.REJECTED));

        return result;
    }

    @Transactional
    public void submitReport(String id, Authentication auth)
            throws AuthenticationException {

        Administrator admin = findAdmin(auth);

        Report report = findReport(id);

        report.submitForApproval(admin);

        reports.save(report);
    }

    @Transactional
    public void correctReport(String id, String newPath,
            Authentication auth) throws AuthenticationException {

        Administrator admin = findAdmin(auth);

        Report report = findReport(id);

        report.correctReport(admin, validatePdf(newPath));

        reports.save(report);
    }

    private Report findReport(String id) {

        return reports.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Report not found."));
    }

    private Administrator findAdmin(Authentication auth)
            throws AuthenticationException {

        if (auth == null || !auth.isAuthenticated()) {
            throw new AuthenticationException("Please log in.");
        }

        StaffUser user = staff.findByEmail(auth.getName())
                .orElse(null);

        if (!(user instanceof Administrator)
                || auth.getAuthorities().stream().noneMatch(
                        role -> role.getAuthority().equals("ROLE_ADMIN"))) {

            throw new AuthenticationException(
                    "Administrator access required.");
        }

        return (Administrator) user;
    }

    private String validatePdf(String filePath) {

        try {
            Path root = Path.of(reportDirectory).toRealPath();
            Path file = Path.of(filePath).toRealPath();

            if (!file.startsWith(root)
                    || !Files.isRegularFile(file)
                    || !file.toString().toLowerCase().endsWith(".pdf")) {

                throw new IllegalArgumentException("Invalid report PDF.");
            }

            return file.toString();

        } catch (IOException e) {
            throw new IllegalArgumentException("Report PDF not found.");
        }
    }
}