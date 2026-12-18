package com.companyd.feedback.model;

/** Staff account representing the system administrator. */
public class Administrator extends StaffUser {
    public Administrator(String userId, String name, String email, String password) {
        super(userId, name, email, password);
    }

    @Override
    public String getRole() {
        return "ADMINISTRATOR";
    }
}
