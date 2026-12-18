package com.companyd.feedback.model;

import jakarta.persistence.Entity;

@Entity
public class Administrator extends StaffUser {

    public Administrator() {
    }

    public Administrator(String name, String email, String password) {
        super(name, email, password);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}