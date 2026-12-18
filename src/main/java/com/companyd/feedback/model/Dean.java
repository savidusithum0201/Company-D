package com.companyd.feedback.model;

import jakarta.persistence.Entity;
import com.companyd.feedback.exception.AuthenticationException;

@Entity
public class Dean extends StaffUser {

    public Dean() {
    }

    public Dean(String name, String email, String password) {
        super(name, email, password);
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