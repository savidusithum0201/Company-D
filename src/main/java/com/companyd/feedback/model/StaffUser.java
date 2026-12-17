package com.companyd.feedback.model;

import com.companyd.feedback.util.PasswordUtil;
import com.companyd.feedback.exception.AuthenticationException;

/**
 * Common parent class for staff members.
 * Private fields protect account information (encapsulation).
 */
public abstract class StaffUser {
    private final String userId;
    private final String name;
    private final String email;
    private final String salt;
    private final String passwordHash;
    private boolean authenticated;

    protected StaffUser(String userId, String name, String email, String password) {
        if (isBlank(userId) || isBlank(name) || isBlank(email)
                || password == null || password.length() < 6) {
            throw new IllegalArgumentException(
                    "Enter user ID, name, email and a password of at least 6 characters.");
        }
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.salt = PasswordUtil.createSalt();
        this.passwordHash = PasswordUtil.hashPassword(password, salt);
    }

public boolean login(String password) {
    authenticated = password != null
            && PasswordUtil.verifyPassword(password, salt, passwordHash);
    return authenticated;
}

    public void logout() {
        authenticated = false;
    }

    protected void requireLogin() throws AuthenticationException {
        if (!authenticated) {
            throw new AuthenticationException("Please log in before using this function.");
        }
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public abstract String getRole();

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
