package com.companyd.feedback.model;

import jakarta.persistence.Entity;

@Entity
public class Administrator extends User {

    public Administrator() {
    }

    public Administrator(String name, String email, String password) {
        super(name, email, password);
    }
}
