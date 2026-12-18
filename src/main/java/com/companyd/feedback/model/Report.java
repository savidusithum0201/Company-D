package com.companyd.feedback.model;

import com.companyd.feedback.exception.AuthenticationException;
import com.companyd.feedback.exception.ReportNotApprovedException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Represents a generated feedback report and its approval workflow. */
public class Report {
    private final String reportId;
    private  String filePath;
    private final Long licId;
    private ReportStatus status;
    private Approval approval;
    private final List<AuditLogEntry> auditLog;
    
    public Report(String reportId, String filePath, Long licId) {

   if (reportId == null || reportId.isBlank()
        || filePath == null || filePath.isBlank()
        || licId == null || licId <= 0) {

    throw new IllegalArgumentException(
            "Report ID, file path and LIC ID are required.");
} 

    this.reportId = reportId;
    this.filePath = filePath;
    this.licId = licId;
    this.status = ReportStatus.DRAFT;
    this.auditLog = new ArrayList<>();

    auditLog.add(new AuditLogEntry(
            "SYSTEM", "Report created as DRAFT"));
}

  public String getFilePathForLic(LecturerInCharge lic)
        throws ReportNotApprovedException,
               AuthenticationException {

    lic.requireLogin();

    if (!licId.equals(lic.getUserId())) {
        throw new AuthenticationException(
                "You cannot access another lecturer's report.");
    }

    if (status != ReportStatus.APPROVED) {
        throw new ReportNotApprovedException(
                "The report is not approved.");
    }

    return filePath;
}  

public void submitForApproval(Administrator admin)
        throws AuthenticationException {

    admin.requireLogin();
if (status != ReportStatus.DRAFT) {
    throw new IllegalStateException(
            "Only draft reports can be submitted.");
}
    status = ReportStatus.PENDING_APPROVAL;
    approval = null;

    auditLog.add(new AuditLogEntry(
            admin.getName(), "Submitted for approval"));
}

    public void approve(Dean dean, String comment)
        throws AuthenticationException {

    dean.requireLogin();

    if (status != ReportStatus.PENDING_APPROVAL) {
        throw new IllegalStateException(
                "Only pending reports can be approved.");
    }

    if (comment == null || comment.isBlank()) {
        throw new IllegalArgumentException(
                "Enter an approval comment.");
    }

    status = ReportStatus.APPROVED;
    approval = new Approval(dean.getName(), "APPROVED", comment);

    auditLog.add(new AuditLogEntry(
            dean.getName(), "Approved report"));
}

public void reject(Dean dean, String comment)
        throws AuthenticationException {

    dean.requireLogin();

    if (status != ReportStatus.PENDING_APPROVAL) {
        throw new IllegalStateException(
                "Only pending reports can be rejected.");
    }

    if (comment == null || comment.isBlank()) {
        throw new IllegalArgumentException(
                "A rejection comment is required.");
    }

    status = ReportStatus.REJECTED;
    approval = new Approval(dean.getName(), "REJECTED", comment);

    auditLog.add(new AuditLogEntry(
            dean.getName(), "Rejected report"));
}

  public void correctReport(Administrator admin, String newFilePath)
        throws AuthenticationException {

    admin.requireLogin();

    if (status != ReportStatus.REJECTED) {
        throw new IllegalStateException(
                "Only rejected reports can be corrected.");
    }

    if (newFilePath == null || newFilePath.isBlank()) {
        throw new IllegalArgumentException(
                "A valid file path is required.");
    }

    filePath = newFilePath;
    status = ReportStatus.DRAFT;
    approval = null;

    auditLog.add(new AuditLogEntry(
            admin.getName(), "Report corrected and returned to DRAFT"));
}

    public String getReportId() { return reportId; }
    public String getFilePath() { return filePath; }
    public ReportStatus getStatus() { return status; }
    public Approval getApproval() { return approval; }
    public List<AuditLogEntry> getAuditLog() {
        return Collections.unmodifiableList(auditLog);
    }
    public Long getLicId() {
    return licId;
}
}
