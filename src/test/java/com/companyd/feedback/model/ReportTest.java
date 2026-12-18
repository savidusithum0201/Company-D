package com.companyd.feedback.model;

import com.companyd.feedback.exception.AuthenticationException;
import com.companyd.feedback.exception.ReportNotApprovedException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.util.ReflectionTestUtils;
import static org.junit.jupiter.api.Assertions.*;

public class ReportTest {

    private void authenticate(StaffUser staff) {
        SecurityContextHolder.getContext().setAuthentication(
                new TestingAuthenticationToken(
                        staff.getEmail(), null,
                        "ROLE_" + staff.getRole()));
    }

    @AfterEach
    public void clearAuthentication() {
        SecurityContextHolder.clearContext();
    }

    @Test
    public void testApprovalWorkflow() throws Exception {

        Administrator admin = new Administrator(
                "Admin", "admin@example.com", "Test1234");

        Dean dean = new Dean(
                "Dean", "dean@example.com", "Test1234");

        LecturerInCharge lic = new LecturerInCharge(
                "Lecturer", "lic@example.com", "Test1234");

        LecturerInCharge otherLic = new LecturerInCharge(
                "Other Lecturer", "other@example.com", "Test1234");

        ReflectionTestUtils.setField(lic, "userId", 1L);
        ReflectionTestUtils.setField(otherLic, "userId", 2L);

        Report report = new Report(
                "R001", "reports/report.pdf", 1L);

        assertEquals(ReportStatus.DRAFT, report.getStatus());

        assertThrows(AuthenticationException.class,
                () -> report.submitForApproval(admin));

        authenticate(admin);
        report.submitForApproval(admin);

        assertEquals(ReportStatus.PENDING_APPROVAL,
                report.getStatus());

        authenticate(lic);

        assertThrows(ReportNotApprovedException.class,
                () -> lic.viewApprovedReport(report));

        authenticate(dean);
        dean.approveReport(report, "Approved");

        assertEquals(ReportStatus.APPROVED, report.getStatus());

        authenticate(lic);

        assertEquals("reports/report.pdf",
                lic.viewApprovedReport(report));

        authenticate(otherLic);

        assertThrows(AuthenticationException.class,
                () -> otherLic.viewApprovedReport(report));

        assertEquals(3, report.getAuditLog().size());
    }

    @Test
    public void testRejectionAndResubmission() throws Exception {

        Administrator admin = new Administrator(
                "Admin", "admin@example.com", "Test1234");

        Dean dean = new Dean(
                "Dean", "dean@example.com", "Test1234");

        Report report = new Report(
                "R002", "reports/original.pdf", 1L);

        authenticate(admin);
        report.submitForApproval(admin);

        authenticate(dean);
        dean.rejectReport(report, "Correct the summary");

        assertEquals(ReportStatus.REJECTED, report.getStatus());

        assertEquals("Correct the summary",
                report.getApproval().getComment());

        assertEquals("Rejected report",
                report.getAuditLog().get(2).getAction());

        authenticate(admin);
        report.correctReport(admin, "reports/corrected.pdf");

        assertEquals(ReportStatus.DRAFT, report.getStatus());

        report.submitForApproval(admin);

        authenticate(dean);
        dean.approveReport(report, "Correction accepted");

        assertEquals(ReportStatus.APPROVED, report.getStatus());

        assertEquals("reports/corrected.pdf",
                report.getFilePath());

        assertEquals(6, report.getAuditLog().size());
    }
}