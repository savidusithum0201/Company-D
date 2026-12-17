package com.companyd.feedback.exception;

/** Thrown when an email cannot be delivered. */
public class EmailDeliveryException extends Exception {

    public EmailDeliveryException(String message) {
        super(message);
    }

    public EmailDeliveryException(String message, Throwable cause) {
        super(message, cause);
    }
}