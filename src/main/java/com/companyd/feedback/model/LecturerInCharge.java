package com.companyd.feedback.model;

import com.companyd.feedback.exception.AuthenticationException;
import com.companyd.feedback.exception.ReportNotApprovedException;

public class LecturerInCharge extends StaffUser {

    public LecturerInCharge(String userId, String name,
            String email, String password) {
        super(userId, name, email, password);
    }

    @Override
    public String getRole() {
        return "LECTURER_IN_CHARGE";
    }

    public String viewApprovedReport(Report report)
            throws AuthenticationException,
                   ReportNotApprovedException {
        return report.getFilePathForLic(this);
    }
}