package com.companyd.feedback.model;

import com.companyd.feedback.exception.AuthenticationException;

public class Dean extends StaffUser {

    public Dean(String userId, String name,
            String email, String password) {
        super(userId, name, email, password);
    }

    @Override
    public String getRole() {
        return "DEAN";
    }

    public void approveReport(Report report, String comment)
            throws AuthenticationException {
        report.approve(this, comment);
    }

    public void rejectReport(Report report, String comment)
            throws AuthenticationException {
        report.reject(this, comment);
    }
}