package com.companyd.feedback.model;

import jakarta.persistence.Entity;

@Entity
public class LecturerInCharge extends User {

    public LecturerInCharge() {
    }

    public LecturerInCharge(String name, String email, String password) {
        super(name, email, password);
    }
}
