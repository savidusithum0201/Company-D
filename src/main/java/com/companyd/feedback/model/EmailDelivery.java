package com.companyd.feedback.model;

import java.time.LocalDateTime;

/** Records the delivery state of one report email. */
public class EmailDelivery {

    private DeliveryStatus status;
    private int attemptCount;
    private LocalDateTime lastAttempt;

    public EmailDelivery() {
        this.status = DeliveryStatus.RETRYING; // not sent yet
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

    public DeliveryStatus getStatus() { return status; }
    public int getAttemptCount() { return attemptCount; }
    public LocalDateTime getLastAttempt() { return lastAttempt; }
}