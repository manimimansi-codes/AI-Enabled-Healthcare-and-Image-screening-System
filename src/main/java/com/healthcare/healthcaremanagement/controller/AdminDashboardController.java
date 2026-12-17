package com.healthcare.healthcaremanagement.controller;

import com.healthcare.healthcaremanagement.dto.CreateStaffRequest;
import com.healthcare.healthcaremanagement.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminDashboardController {

    private final AuthService authService;

    public AdminDashboardController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("staffRequest", new CreateStaffRequest());
        return "admin/dashboard";
    }

    @PostMapping("/admin/create-staff")
    public String createStaff(@Valid @ModelAttribute("staffRequest") CreateStaffRequest request,
                              BindingResult result,
                              Model model) {
        if (result.hasErrors()) {
            return "admin/dashboard";
        }
        try {
            authService.createStaff(request);
            model.addAttribute("success", "Staff account created successfully for " + request.getEmail());
            model.addAttribute("staffRequest", new CreateStaffRequest());
            return "admin/dashboard";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "admin/dashboard";
        }
    }
}