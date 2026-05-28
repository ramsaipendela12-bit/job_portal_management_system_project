package com.jobportal.service;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    public Job findById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
    }

    public List<Job> findActiveJobs() {
        return jobRepository.findByActiveTrueOrderByPostedAtDesc();
    }

    public List<Job> findByEmployer(User employer) {
        return jobRepository.findByPostedByOrderByPostedAtDesc(employer);
    }

    public List<Job> searchJobs(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findActiveJobs();
        }
        return jobRepository.searchJobs(keyword.trim());
    }

    public List<Job> filterJobs(String category, String location, String type) {
        return jobRepository.filterJobs(
                (category != null && !category.isEmpty()) ? category : null,
                (location != null && !location.isEmpty()) ? location : null,
                (type != null && !type.isEmpty()) ? type : null
        );
    }

    public Job updateJob(Long id, Job updatedJob) {
        Job job = findById(id);
        job.setTitle(updatedJob.getTitle());
        job.setDescription(updatedJob.getDescription());
        job.setCategory(updatedJob.getCategory());
        job.setLocation(updatedJob.getLocation());
        job.setExperienceRequired(updatedJob.getExperienceRequired());
        job.setSkillsRequired(updatedJob.getSkillsRequired());
        job.setSalaryMin(updatedJob.getSalaryMin());
        job.setSalaryMax(updatedJob.getSalaryMax());
        job.setEmploymentType(updatedJob.getEmploymentType());
        return jobRepository.save(job);
    }

    public void deleteJob(Long id) {
        Job job = findById(id);
        job.setActive(false);
        jobRepository.save(job);
    }

    public long countByEmployer(User employer) {
        return jobRepository.countByEmployer(employer);
    }

    public long getApplicationCount(Job job) {
        return applicationRepository.countByJob(job);
    }
}
