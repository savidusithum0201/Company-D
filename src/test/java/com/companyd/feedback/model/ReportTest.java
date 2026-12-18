package com.companyd.feedback.model;

import com.companyd.feedback.exception.AuthenticationException;
import com.companyd.feedback.exception.ReportNotApprovedException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReportTest {

    @Test
    public void testApprovalWorkflow() throws Exception {

        Administrator admin = new Administrator(
                "A001", "Admin", "admin@example.com", "Test1234");

        Dean dean = new Dean(
                "D001", "Dean", "dean@example.com", "Test1234");

        LecturerInCharge lic = new LecturerInCharge(
                "L001", "Lecturer", "lic@example.com", "Test1234");

        LecturerInCharge otherLic = new LecturerInCharge(
                "L002", "Other Lecturer", "other@example.com", "Test1234");

        admin.login("Test1234");
        dean.login("Test1234");
        lic.login("Test1234");
        otherLic.login("Test1234");

        Report report = new Report(
                "R001", "reports/report.pdf", "L001");

        assertEquals(ReportStatus.DRAFT, report.getStatus());

        report.submitForApproval(admin);

        assertEquals(ReportStatus.PENDING_APPROVAL,
                report.getStatus());

        assertThrows(ReportNotApprovedException.class,
                () -> lic.viewApprovedReport(report));

        dean.approveReport(report, "Approved");

        assertEquals(ReportStatus.APPROVED, report.getStatus());

        assertEquals("reports/report.pdf",
                lic.viewApprovedReport(report));

        assertThrows(AuthenticationException.class,
                () -> otherLic.viewApprovedReport(report));

        assertEquals(3, report.getAuditLog().size());
    }

    @Test
    public void testRejectionAndResubmission() throws Exception {

        Administrator admin = new Administrator(
                "A001", "Admin", "admin@example.com", "Test1234");

        Dean dean = new Dean(
                "D001", "Dean", "dean@example.com", "Test1234");

        admin.login("Test1234");
        dean.login("Test1234");

        Report report = new Report(
                "R002", "reports/original.pdf", "L001");

        report.submitForApproval(admin);

        dean.rejectReport(report, "Correct the summary");

        assertEquals(ReportStatus.REJECTED, report.getStatus());

        assertEquals("Correct the summary",
                report.getApproval().getComment());

        assertEquals("Rejected report",
                report.getAuditLog().get(2).getAction());

        report.correctReport(admin, "reports/corrected.pdf");

        assertEquals(ReportStatus.DRAFT, report.getStatus());

        report.submitForApproval(admin);

        dean.approveReport(report, "Correction accepted");

        assertEquals(ReportStatus.APPROVED, report.getStatus());

        assertEquals("reports/corrected.pdf",
                report.getFilePath());

        assertEquals(6, report.getAuditLog().size());
    }
}