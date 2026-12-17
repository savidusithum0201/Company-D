package com.companyd.feedback.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/** Records the delivery state of one report email (stored in the database). */
@Entity
@Table(name = "email_delivery")
public class EmailDelivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String reportId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeliveryStatus status;

    private int attemptCount;
    private LocalDateTime lastAttempt;

    protected EmailDelivery() { }   // required by JPA

    public EmailDelivery(String reportId) {
        if (reportId == null || reportId.isBlank()) {
            throw new IllegalArgumentException("reportId is required");
        }
        this.reportId = reportId;
        this.status = DeliveryStatus.RETRYING;
        this.attemptCount = 0;
    }

    /** Called after each attempt to record what happened. */
    public void recordAttempt(DeliveryStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        this.status = newStatus;
        this.attemptCount++;
        this.lastAttempt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getReportId() { return reportId; }
    public DeliveryStatus getStatus() { return status; }
    public int getAttemptCount() { return attemptCount; }
    public LocalDateTime getLastAttempt() { return lastAttempt; }
}