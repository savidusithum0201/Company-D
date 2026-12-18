package com.companyd.feedback.model;

import jakarta.persistence.Entity;
import com.companyd.feedback.exception.AuthenticationException;
import com.companyd.feedback.exception.ReportNotApprovedException;

@Entity
public class LecturerInCharge extends StaffUser {

    public LecturerInCharge() {
    }

    public LecturerInCharge(String name, String email, String password) {
        super(name, email, password);
    }

    @Override
    public String getRole() {
        return "STAFF";
    }

    public String viewApprovedReport(Report report)
            throws AuthenticationException,
                   ReportNotApprovedException {
        return report.getFilePathForLic(this);
    }
}