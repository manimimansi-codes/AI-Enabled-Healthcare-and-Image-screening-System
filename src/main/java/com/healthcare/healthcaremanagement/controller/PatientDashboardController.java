package com.healthcare.healthcaremanagement.controller;

import com.healthcare.healthcaremanagement.entity.User;
import com.healthcare.healthcaremanagement.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PatientDashboardController {

    private final UserRepository userRepository;

    public PatientDashboardController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/patient/dashboard")
    public String patientDashboard(Authentication authentication, Model model) {
        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("Authenticated user not found"));
        model.addAttribute("currentUser", user);
        return "patient/dashboard";
    }
}