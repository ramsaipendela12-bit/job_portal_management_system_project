package com.jobportal.controller;

import com.jobportal.entity.*;
import com.jobportal.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employer")
public class EmployerController {

    @Autowired private UserService userService;
    @Autowired private JobService jobService;
    @Autowired private ApplicationService applicationService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User employer = userService.findByEmail(auth.getName());
        model.addAttribute("user", employer);
        model.addAttribute("jobs", jobService.findByEmployer(employer));
        model.addAttribute("totalJobs", jobService.countByEmployer(employer));
        model.addAttribute("totalApplications", applicationService.countByEmployer(employer));
        model.addAttribute("shortlisted", applicationService.countShortlistedByEmployer(employer));
        return "employer/dashboard";
    }

    @GetMapping("/post-job")
    public String showPostJob(Model model) {
        model.addAttribute("job", new Job());
        return "employer/post-job";
    }

    @PostMapping("/post-job")
    public String postJob(Authentication auth, @Valid @ModelAttribute("job") Job job,
                          BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) return "employer/post-job";
        User employer = userService.findByEmail(auth.getName());
        job.setPostedBy(employer);
        job.setActive(true);
        jobService.createJob(job);
        ra.addFlashAttribute("success", "Job posted successfully!");
        return "redirect:/employer/dashboard";
    }

    @GetMapping("/edit-job/{id}")
    public String showEditJob(@PathVariable Long id, Model model) {
        model.addAttribute("job", jobService.findById(id));
        return "employer/edit-job";
    }

    @PostMapping("/edit-job/{id}")
    public String editJob(@PathVariable Long id, @Valid @ModelAttribute("job") Job job,
                          BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) return "employer/edit-job";
        jobService.updateJob(id, job);
        ra.addFlashAttribute("success", "Job updated successfully!");
        return "redirect:/employer/dashboard";
    }

    @PostMapping("/delete-job/{id}")
    public String deleteJob(@PathVariable Long id, RedirectAttributes ra) {
        jobService.deleteJob(id);
        ra.addFlashAttribute("success", "Job deactivated successfully!");
        return "redirect:/employer/dashboard";
    }

    @GetMapping("/applicants/{jobId}")
    public String viewApplicants(@PathVariable Long jobId, Model model) {
        Job job = jobService.findById(jobId);
        model.addAttribute("job", job);
        model.addAttribute("applications", applicationService.findByJob(job));
        return "employer/applicants";
    }

    @PostMapping("/application/{id}/status")
    public String updateApplicationStatus(@PathVariable Long id, @RequestParam String status,
                                          @RequestParam Long jobId, RedirectAttributes ra) {
        applicationService.updateStatus(id, ApplicationStatus.valueOf(status));
        ra.addFlashAttribute("success", "Application status updated!");
        return "redirect:/employer/applicants/" + jobId;
    }
}
