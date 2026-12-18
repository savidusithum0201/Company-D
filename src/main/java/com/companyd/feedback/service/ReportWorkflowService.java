package com.companyd.feedback.service;

import com.companyd.feedback.exception.AuthenticationException;
import com.companyd.feedback.model.Dean;
import com.companyd.feedback.model.Report;
import com.companyd.feedback.model.ReportStatus;
import com.companyd.feedback.model.StaffUser;
import com.companyd.feedback.repository.ReportRepository;
import com.companyd.feedback.repository.StaffUserRepository;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReportWorkflowService {

    private final ReportRepository reportRepository;
    private final StaffUserRepository staffRepository;

    public ReportWorkflowService(
            ReportRepository reportRepository,
            StaffUserRepository staffRepository) {

        this.reportRepository = reportRepository;
        this.staffRepository = staffRepository;
    }

    @Transactional(readOnly = true)
    public List<Report> getPendingReports(Authentication auth)
            throws AuthenticationException {

        findDean(auth);

        return reportRepository.findByStatus(
                ReportStatus.PENDING_APPROVAL);
    }

    @Transactional
    public Report approveReport(String reportId, String comment,
            Authentication auth) throws AuthenticationException {

        Dean dean = findDean(auth);
        Report report = findReport(reportId);

        dean.approveReport(report, comment);

        return reportRepository.save(report);
    }

    @Transactional
    public void rejectReport(String reportId, String comment,
            Authentication auth) throws AuthenticationException {

        Dean dean = findDean(auth);
        Report report = findReport(reportId);

        dean.rejectReport(report, comment);

        reportRepository.save(report);
    }

    private Report findReport(String reportId) {
        return reportRepository.findById(reportId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Report not found."));
    }

    private Dean findDean(Authentication auth)
            throws AuthenticationException {

        if (auth == null || !auth.isAuthenticated()) {
            throw new AuthenticationException("Please log in.");
        }

        StaffUser staff = staffRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new AuthenticationException(
                        "Staff account not found."));

        if (!(staff instanceof Dean)) {
            throw new AuthenticationException("Dean access required.");
        }

        boolean deanRole = auth.getAuthorities().stream()
                .anyMatch(role -> role.getAuthority().equals("ROLE_DEAN"));

        if (!deanRole) {
            throw new AuthenticationException("Access denied.");
        }

        return (Dean) staff;
    }
}