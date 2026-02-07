package com.jobmanagement.apcproject.service;

import com.jobmanagement.apcproject.model.Job;
import com.jobmanagement.apcproject.model.User;

import java.util.List;
import java.util.Optional;

public interface VendorService {
    // Vendor management
    User createVendor(User vendor);
    Optional<User> getVendorByEmail(String email);
    List<User> getAllVendors();
    User updateVendor(Long id, User vendor);
    void deleteVendor(Long id);

    // Business logic
    List<Job> getAllJobsByVendor(Long vendorId);
    Optional<Job> getJobById(Long vendorId, Long jobId);
    Job createJob(Job job);
    Job updateJob(Long vendorId, Long jobId, Job job);
    void deleteJob(Long vendorId, Long jobId);
}


