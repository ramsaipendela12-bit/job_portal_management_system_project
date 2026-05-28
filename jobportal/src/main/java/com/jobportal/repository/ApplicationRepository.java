package com.jobportal.repository;

import com.jobportal.entity.Application;
import com.jobportal.entity.ApplicationStatus;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByApplicantOrderByAppliedAtDesc(User applicant);
    List<Application> findByJobOrderByAppliedAtDesc(Job job);
    Optional<Application> findByApplicantAndJob(User applicant, Job job);
    boolean existsByApplicantAndJob(User applicant, Job job);

    @Query("SELECT COUNT(a) FROM Application a WHERE a.job.postedBy = :employer")
    long countApplicationsByEmployer(@Param("employer") User employer);

    @Query("SELECT COUNT(a) FROM Application a WHERE a.job.postedBy = :employer AND a.status = :status")
    long countApplicationsByEmployerAndStatus(@Param("employer") User employer, @Param("status") ApplicationStatus status);

    @Query("SELECT COUNT(a) FROM Application a WHERE a.job = :job")
    long countByJob(@Param("job") Job job);
}
