package com.companyd.feedback.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                // Public pages
                .requestMatchers(
                    "/login",
                    "/css/**",
                    "/js/**",
                    "/images/**"
                ).permitAll()

                // Administrator access
                .requestMatchers("/admin/**")
                .hasRole("ADMIN")

                // Staff access
                .requestMatchers("/lecturer/**")
                .hasRole("STAFF")
                    
                // Dean access
                .requestMatchers("/dean/**")
                .hasRole("DEAN")

                // Student feedback pages
                .requestMatchers("/student/**")
                .permitAll()

                // Other pages require authentication
                .anyRequest().authenticated()
            )

            // Login configuration
            .formLogin(form -> form
            .loginPage("/login")
            .defaultSuccessUrl("/staff/home", false)
            .permitAll()
        )

            // Logout configuration
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }

    // Password encryption
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
