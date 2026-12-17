package com.companyd.feedback.model;

/** The possible states of an email delivery attempt. */
public enum DeliveryStatus {
    SENT,
    FAILED,
    RETRYING
}