package com.companyd.feedback.exception;

/** Raised when a staff member tries to use a protected action without logging in. */
public class AuthenticationException extends Exception {
    public AuthenticationException(String message) {
        super(message);
    }
}
