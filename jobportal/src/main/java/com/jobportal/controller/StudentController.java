package com.jobportal.controller;

import com.jobportal.entity.*;
import com.jobportal.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired private UserService userService;
    @Autowired private JobService jobService;
    @Autowired private ApplicationService applicationService;
    @Autowired private FileStorageService fileStorageService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName());
        model.addAttribute("user", user);
        model.addAttribute("applications", applicationService.findByApplicant(user));
        model.addAttribute("jobs", jobService.findActiveJobs());
        return "student/dashboard";
    }

    @GetMapping("/profile")
    public String profile(Authentication auth, Model model) {
        model.addAttribute("user", userService.findByEmail(auth.getName()));
        return "student/profile";
    }

    @PostMapping("/profile")
    public String updateProfile(Authentication auth, @ModelAttribute User updatedUser, RedirectAttributes ra) {
        User user = userService.findByEmail(auth.getName());
        userService.updateProfile(user.getId(), updatedUser);
        ra.addFlashAttribute("success", "Profile updated successfully!");
        return "redirect:/student/profile";
    }

    @PostMapping("/upload-resume")
    public String uploadResume(Authentication auth, @RequestParam("resume") MultipartFile file, RedirectAttributes ra) {
        try {
            User user = userService.findByEmail(auth.getName());
            String path = fileStorageService.storeFile(file, user.getId());
            userService.updateResumePath(user.getId(), path);
            ra.addFlashAttribute("success", "Resume uploaded successfully!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Failed to upload resume: " + e.getMessage());
        }
        return "redirect:/student/profile";
    }

    @PostMapping("/apply/{jobId}")
    public String applyForJob(Authentication auth, @PathVariable Long jobId,
                              @RequestParam(required = false) String coverLetter, RedirectAttributes ra) {
        try {
            User user = userService.findByEmail(auth.getName());
            Job job = jobService.findById(jobId);
            applicationService.apply(user, job, coverLetter);
            ra.addFlashAttribute("success", "Application submitted successfully!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/student/dashboard";
    }

    @GetMapping("/applications")
    public String myApplications(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName());
        model.addAttribute("applications", applicationService.findByApplicant(user));
        return "student/applications";
    }
}
