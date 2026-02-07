package com.jobmanagement.apcproject.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
public class Job {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @ManyToOne
    @JoinColumn(name = "vendor_id", nullable = false)  // FK to User (Vendor)
    private User vendor;

    @Column(nullable = false)
    private String status;  // e.g., OPEN, CLOSED, IN_PROGRESS

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public Job() {
        this.createdAt = LocalDateTime.now();
        this.status = "OPEN";
    }

    public Job(Long jobId, String title, String description, User vendor,
               String status, LocalDateTime createdAt) {
        this.jobId = jobId;
        this.title = title;
        this.description = description;
        this.vendor = vendor;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getVendor() {
        return vendor;
    }

    public void setVendor(User vendor) {
        this.vendor = vendor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
