package com.jobportal.controller;

import com.jobportal.service.ApplicationService;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import com.jobportal.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/jobs")
public class JobController {

    @Autowired private JobService jobService;
    @Autowired private ApplicationService applicationService;
    @Autowired private UserService userService;

    @GetMapping
    public String listJobs(Model model) {
        model.addAttribute("jobs", jobService.findActiveJobs());
        return "job/list";
    }

    @GetMapping("/search")
    public String searchJobs(@RequestParam(required = false) String keyword,
                             @RequestParam(required = false) String category,
                             @RequestParam(required = false) String location,
                             @RequestParam(required = false) String type,
                             Model model) {
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("jobs", jobService.searchJobs(keyword));
        } else {
            model.addAttribute("jobs", jobService.filterJobs(category, location, type));
        }
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        model.addAttribute("location", location);
        model.addAttribute("type", type);
        return "job/list";
    }

    @GetMapping("/{id}")
    public String jobDetail(@PathVariable Long id, Model model, Authentication auth) {
        var job = jobService.findById(id);
        model.addAttribute("job", job);
        model.addAttribute("applicationCount", jobService.getApplicationCount(job));
        if (auth != null) {
            User user = userService.findByEmail(auth.getName());
            model.addAttribute("hasApplied", applicationService.hasApplied(user, job));
        }
        return "job/detail";
    }
}
