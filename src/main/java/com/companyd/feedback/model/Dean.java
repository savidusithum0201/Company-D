package com.companyd.feedback.model;

import jakarta.persistence.Entity;

@Entity
public class Dean extends User {

    public Dean() {
    }

    public Dean(String name, String email, String password) {
        super(name, email, password);
    }
}
