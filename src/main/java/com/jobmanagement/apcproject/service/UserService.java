package com.jobmanagement.apcproject.service;

import com.jobmanagement.apcproject.model.Application;
import com.jobmanagement.apcproject.model.Job;
import com.jobmanagement.apcproject.model.Role;
import com.jobmanagement.apcproject.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    // User management
    User createUser(User user);
    Optional<User> getUserById(Long id);
    List<User> getAllUsers();
    User updateUser(Long id, User user);
    void deleteUser(Long id);

    // Business logic
    List<Job> viewAllJobs();
    Optional<Job> viewJobById(Long id);
    Application applyForJob(Long userId, Long jobId);

    // New methods
    List<User> getUsersByRole();   // e.g. pass "USER"
    Optional<User> getUserByEmail(String email);
}
