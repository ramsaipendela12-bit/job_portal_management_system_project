package com.jobportal.controller;

import com.jobportal.entity.Role;
import com.jobportal.entity.User;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    @Autowired private JobService jobService;
    @Autowired private UserService userService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("jobs", jobService.findActiveJobs());
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") User user, BindingResult result,
                           @RequestParam String role, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) return "register";
        try {
            user.setRole(Role.valueOf(role));
            userService.registerUser(user);
            redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
            return "redirect:/login";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/register";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth) {
        User user = userService.findByEmail(auth.getName());
        return switch (user.getRole()) {
            case ADMIN -> "redirect:/admin/dashboard";
            case EMPLOYER -> "redirect:/employer/dashboard";
            case STUDENT -> "redirect:/student/dashboard";
        };
    }
}
