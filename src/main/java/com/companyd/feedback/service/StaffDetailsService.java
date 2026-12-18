package com.companyd.feedback.service;

import com.companyd.feedback.model.StaffUser;
import com.companyd.feedback.repository.StaffUserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class StaffDetailsService implements UserDetailsService {

    private final StaffUserRepository repository;

    public StaffDetailsService(StaffUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {

        StaffUser staff = repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Staff account not found."));

        return User.withUsername(staff.getEmail())
                .password(staff.getPassword())
                .roles(staff.getRole())
                .build();
    }
}