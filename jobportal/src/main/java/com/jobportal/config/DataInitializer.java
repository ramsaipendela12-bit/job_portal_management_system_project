package com.jobportal.config;
import java.time.LocalDateTime;
import com.jobportal.entity.*;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private JobRepository jobRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {

            // Create admin
            User admin = new User();
            admin.setFullName("Admin User");
            admin.setEmail("admin@jobportal.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);

            // Create employer
            User employer = new User();
            employer.setFullName("Tech Corp HR");
            employer.setEmail("employer@techcorp.com");
            employer.setPassword(passwordEncoder.encode("employer123"));
            employer.setRole(Role.EMPLOYER);
            employer.setCompany("Tech Corp");
            userRepository.save(employer);

            // Create student
            User student = new User();
            student.setFullName("John Student");
            student.setEmail("student@college.com");
            student.setPassword(passwordEncoder.encode("student123"));
            student.setRole(Role.STUDENT);
            student.setSkills("Java, Python, React");
            userRepository.save(student);

            // Create job 1
            Job job1 = new Job();
            job1.setTitle("Java Developer Intern");
            job1.setDescription("Looking for a passionate Java developer intern to join our team. You will work on enterprise applications using Spring Boot and microservices architecture.");
            job1.setCategory("IT");
            job1.setLocation("Bangalore");
            job1.setExperienceRequired("0-1 years");
            job1.setSkillsRequired("Java, Spring Boot, SQL");
            job1.setSalaryMin(15000.0);
            job1.setSalaryMax(25000.0);
            job1.setEmploymentType("Internship");
            job1.setActive(true);
            job1.setPostedBy(employer);
            job1.setPostedAt(LocalDateTime.now());
            jobRepository.save(job1);

            // Create job 2
            Job job2 = new Job();
            job2.setTitle("Frontend Developer");
            job2.setDescription("We are seeking a creative frontend developer proficient in modern JavaScript frameworks. You will be responsible for building responsive and user-friendly web interfaces.");
            job2.setCategory("IT");
            job2.setLocation("Mumbai");
            job2.setExperienceRequired("1-3 years");
            job2.setSkillsRequired("React, JavaScript, CSS, HTML5");
            job2.setSalaryMin(40000.0);
            job2.setSalaryMax(60000.0);
            job2.setEmploymentType("Full-time");
            job2.setActive(true);
            job2.setPostedBy(employer);
            job2.setPostedAt(LocalDateTime.now());
            jobRepository.save(job2);

            // Create job 3
            Job job3 = new Job();
            job3.setTitle("Data Analyst");
            job3.setDescription("Join our analytics team to work with large datasets. You will create dashboards, generate insights, and support business decision-making with data-driven recommendations.");
            job3.setCategory("Analytics");
            job3.setLocation("Hyderabad");
            job3.setExperienceRequired("0-2 years");
            job3.setSkillsRequired("Python, SQL, Excel, Tableau");
            job3.setSalaryMin(30000.0);
            job3.setSalaryMax(45000.0);
            job3.setEmploymentType("Full-time");
            job3.setActive(true);
            job3.setPostedBy(employer);
            job3.setPostedAt(LocalDateTime.now());
            jobRepository.save(job3);

            System.out.println("=== Sample data initialized ===");
            System.out.println("Admin: admin@jobportal.com / admin123");
            System.out.println("Employer: employer@techcorp.com / employer123");
            System.out.println("Student: student@college.com / student123");
        }
    }
}