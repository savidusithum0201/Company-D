package com.companyd.feedback.exception;

/** Raised when an LIC tries to access a report that is not approved. */
public class ReportNotApprovedException extends Exception {
    public ReportNotApprovedException(String message) {
        super(message);
    }
}
