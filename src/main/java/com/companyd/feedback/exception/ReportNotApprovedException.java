package com.companyd.feedback.exception;

/** Thrown when someone tries to email a report that is not APPROVED. */
public class ReportNotApprovedException extends RuntimeException {
    public ReportNotApprovedException(String message) {
        super(message);
    }
}