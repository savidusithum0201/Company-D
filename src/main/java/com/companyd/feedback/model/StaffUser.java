package com.companyd.feedback.model;

import jakarta.persistence.Entity;
import com.companyd.feedback.exception.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

@Entity
public abstract class StaffUser extends User {

    private static final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public StaffUser() {
    }

    public StaffUser(String name, String email, String password) {
        super(name, email, encoder.encode(password));
    }

    public boolean login(String password) {
        return password != null
                && getPassword() != null
                && encoder.matches(password, getPassword());
    }

    public abstract String getRole();

    protected void requireLogin() throws AuthenticationException {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()
                || !getEmail().equals(auth.getName())) {

            throw new AuthenticationException(
                    "Please log in first.");
        }

        for (GrantedAuthority authority : auth.getAuthorities()) {
            if (authority.getAuthority().equals("ROLE_" + getRole())) {
                return;
            }
        }

        throw new AuthenticationException("Access denied.");
    }
}