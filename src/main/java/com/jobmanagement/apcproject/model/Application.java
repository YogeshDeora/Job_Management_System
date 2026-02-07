package com.jobmanagement.apcproject.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long applicationId;

    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)   // FK to Job
    private Job job;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)  // FK to User (Applicant)
    private User applicant;

    @Column(nullable = false)
    private String status; // PENDING, ACCEPTED, REJECTED

    @Column(nullable = false)
    private LocalDateTime appliedAt;

    // -------------------- Constructors --------------------
    public Application() {
        this.appliedAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    public Application(Long applicationId, Job job, User applicant, String status, LocalDateTime appliedAt) {
        this.applicationId = applicationId;
        this.job = job;
        this.applicant = applicant;
        this.status = status;
        this.appliedAt = appliedAt;
    }

    // -------------------- Getters & Setters --------------------
    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public User getApplicant() {
        return applicant;
    }

    public void setApplicant(User applicant) {
        this.applicant = applicant;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }

    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }
}

