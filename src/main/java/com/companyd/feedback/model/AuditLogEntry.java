package com.companyd.feedback.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;
import java.time.LocalDateTime;

@Embeddable
public class AuditLogEntry {

    private String actor;
    private String action;

    @Column(name = "action_time")
    private LocalDateTime timestamp;

    protected AuditLogEntry() {
    }

    public AuditLogEntry(String actor, String action) {
        this.actor = actor;
        this.action = action;
        this.timestamp = LocalDateTime.now();
    }

    public String getActor() {
        return actor;
    }

    public String getAction() {
        return action;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return timestamp + " | " + actor + " | " + action;
    }
}