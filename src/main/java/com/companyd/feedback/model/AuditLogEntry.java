package com.companyd.feedback.model;
import java.time.LocalDateTime;

/**
 * Records report workflow actions only.
 * Do not add student names, IDs, IP addresses or feedback answers here.
 */
public class AuditLogEntry {
    private final String actor;
    private final String action;
    private final LocalDateTime timestamp;

    public AuditLogEntry(String actor, String action) {
        this.actor = actor;
        this.action = action;
        this.timestamp = LocalDateTime.now();
    }

    public String getActor() { return actor; }
    public String getAction() { return action; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return timestamp + " | " + actor + " | " + action;
    }
}
