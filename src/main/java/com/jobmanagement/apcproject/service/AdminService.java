package com.jobmanagement.apcproject.service;

import com.jobmanagement.apcproject.model.Application;
import com.jobmanagement.apcproject.model.Job;
import com.jobmanagement.apcproject.model.User;

import java.util.List;
import java.util.Optional;

public interface AdminService {
    // Admin can manage all
    List<User> getAllUsers();
    List<User> getAllVendors();
    List<Job> getAllJobs();
    List<Application> getAllApplications();

    Optional<User> getUserById(Long id);
    Optional<Job> getJobById(Long id);
    Optional<Application> getApplicationById(Long id);

    User createUser(User user);
    User createVendor(User vendor);
    Job createJob(Job job);
    void deleteUser(Long id);
    void deleteJob(Long id);
    void deleteApplication(Long id);
}
