package com.healthcare.healthcaremanagement.config;

import com.healthcare.healthcaremanagement.entity.User;
import com.healthcare.healthcaremanagement.entity.enums.Role;
import com.healthcare.healthcaremanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@healthcare.local")) {
            User admin = new User();
            admin.setName("System Admin");
            admin.setEmail("admin@healthcare.local");
            admin.setPasswordHash(passwordEncoder.encode("Admin@123"));
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);
            userRepository.save(admin);
            System.out.println(">>> Seed Admin created: admin@healthcare.local / Admin@123");
        }
    }
}