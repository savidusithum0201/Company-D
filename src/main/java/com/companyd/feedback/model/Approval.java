package com.companyd.feedback.model;

import java.time.LocalDateTime;

/** Stores the Dean's decision and comment for a report. */
public class Approval {
    private final String deanName;
    private final String decision;
    private final String comment;
    private final LocalDateTime decisionDate;

    public Approval(String deanName, String decision, String comment) {
        this.deanName = deanName;
        this.decision = decision;
        this.comment = comment;
        this.decisionDate = LocalDateTime.now();
    }

    public String getDeanName() { return deanName; }
    public String getDecision() { return decision; }
    public String getComment() { return comment; }
    public LocalDateTime getDecisionDate() { return decisionDate; }
}
