package com.companyd.feedback.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;
import java.time.LocalDateTime;

@Embeddable
public class Approval {

    private String deanName;
    private String decision;

    @Column(length = 2000)
    private String comment;

    private LocalDateTime decisionDate;

    protected Approval() {
    }

    public Approval(String deanName, String decision, String comment) {
        this.deanName = deanName;
        this.decision = decision;
        this.comment = comment;
        this.decisionDate = LocalDateTime.now();
    }

    public String getDeanName() {
        return deanName;
    }

    public String getDecision() {
        return decision;
    }

    public String getComment() {
        return comment;
    }

    public LocalDateTime getDecisionDate() {
        return decisionDate;
    }
}