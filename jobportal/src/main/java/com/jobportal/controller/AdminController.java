package com.jobportal.controller;

import com.jobportal.entity.Role;
import com.jobportal.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private UserService userService;
    @Autowired private JobService jobService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("students", userService.findByRole(Role.STUDENT));
        model.addAttribute("employers", userService.findByRole(Role.EMPLOYER));
        model.addAttribute("jobs", jobService.findActiveJobs());
        model.addAttribute("totalUsers", userService.findAll().size());
        return "admin/dashboard";
    }

    @PostMapping("/delete-user/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes ra) {
        userService.deleteUser(id);
        ra.addFlashAttribute("success", "User deleted successfully!");
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/delete-job/{id}")
    public String deleteJob(@PathVariable Long id, RedirectAttributes ra) {
        jobService.deleteJob(id);
        ra.addFlashAttribute("success", "Job deactivated!");
        return "redirect:/admin/dashboard";
    }
}
