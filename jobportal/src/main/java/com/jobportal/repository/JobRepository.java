package com.jobportal.repository;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    // ✅ Get all active jobs
    List<Job> findByActiveTrue();

    // ✅ FIX: Required for your error
    List<Job> findByActiveTrueOrderByPostedAtDesc();

    // ✅ Find jobs by employer
    List<Job> findByPostedBy(User postedBy);

    // ✅ Find by category
    List<Job> findByCategoryAndActiveTrue(String category);

    // ✅ Find by location
    List<Job> findByLocationContainingIgnoreCaseAndActiveTrue(String location);

    // ✅ Search jobs (title, description, skills)
    @Query("SELECT j FROM Job j WHERE j.active = true AND " +
           "(LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.skillsRequired) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Job> searchJobs(@Param("keyword") String keyword);

    // ✅ Filter jobs
    @Query("SELECT j FROM Job j WHERE j.active = true " +
           "AND (:category IS NULL OR j.category = :category) " +
           "AND (:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) " +
           "AND (:type IS NULL OR j.employmentType = :type)")
    List<Job> filterJobs(@Param("category") String category,
                         @Param("location") String location,
                         @Param("type") String type);

    // ✅ Count jobs by employer
    @Query("SELECT COUNT(j) FROM Job j WHERE j.postedBy = :employer")
    long countJobsByEmployer(@Param("employer") User employer);
}