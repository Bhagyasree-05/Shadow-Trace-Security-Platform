package com.loganalytics.config;

import com.loganalytics.model.AppUser;
import com.loganalytics.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AppUserRepository userRepository;

    @Override
    public void run(String... args) {

        // Admin user
        if (!userRepository.existsByUsername("admin")) {
            userRepository.save(
                new AppUser(
                    "admin",
                    "admin123",
                    "admin@shadowtrace.com",
                    "ADMIN"
                )
            );
        }

        // Normal user - Alice
        if (!userRepository.existsByUsername("alice")) {
            userRepository.save(
                new AppUser(
                    "alice",
                    "password123",
                    "alice@shadowtrace.com",
                    "USER"
                )
            );
        }

        // Normal user - Bob
        if (!userRepository.existsByUsername("bob")) {
            userRepository.save(
                new AppUser(
                    "bob",
                    "pass456",
                    "bob@shadowtrace.com",
                    "USER"
                )
            );
        }

        // Normal user - Charlie
        if (!userRepository.existsByUsername("charlie")) {
            userRepository.save(
                new AppUser(
                    "charlie",
                    "charlie789",
                    "charlie@shadowtrace.com",
                    "USER"
                )
            );
        }
    }
}