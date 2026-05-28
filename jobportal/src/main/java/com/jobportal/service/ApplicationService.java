package com.jobportal.service;

import com.jobportal.entity.*;
import com.jobportal.exception.DuplicateResourceException;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public Application apply(User applicant, Job job, String coverLetter) {
        if (applicationRepository.existsByApplicantAndJob(applicant, job)) {
            throw new DuplicateResourceException("You have already applied for this job.");
        }
        Application application = new Application();
        application.setApplicant(applicant);
        application.setJob(job);
        application.setCoverLetter(coverLetter);
        application.setStatus(ApplicationStatus.APPLIED);
        return applicationRepository.save(application);
    }

    public List<Application> findByApplicant(User applicant) {
        return applicationRepository.findByApplicantOrderByAppliedAtDesc(applicant);
    }

    public List<Application> findByJob(Job job) {
        return applicationRepository.findByJobOrderByAppliedAtDesc(job);
    }

    public Application updateStatus(Long applicationId, ApplicationStatus status) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        app.setStatus(status);
        return applicationRepository.save(app);
    }

    public long countByEmployer(User employer) {
        return applicationRepository.countApplicationsByEmployer(employer);
    }

    public long countShortlistedByEmployer(User employer) {
        return applicationRepository.countApplicationsByEmployerAndStatus(employer, ApplicationStatus.SHORTLISTED);
    }

    public boolean hasApplied(User applicant, Job job) {
        return applicationRepository.existsByApplicantAndJob(applicant, job);
    }
}
