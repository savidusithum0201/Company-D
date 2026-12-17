package com.companyd.feedback.model;

public class LecturerInCharge extends StaffUser {

    public LecturerInCharge(String userId, String name,
            String email, String password) {
        super(userId, name, email, password);
    }

    @Override
    public String getRole() {
        return "LECTURER_IN_CHARGE";
    }
}