package com.jobmanagement.apcproject.service;

import com.jobmanagement.apcproject.model.Application;
import com.jobmanagement.apcproject.model.User;

import java.util.List;
import java.util.Optional;

public interface ApplicationService {
    List<Application> getAllApplications();
    Optional<Application> getApplicationById(Long id);
    Application createApplication(Application application);
    void deleteApplication(Long id);
    List<Application> getApplicationsByUser(User applicant);

    // By userId
    List<Application> getApplicationsByUserId(Long userId);
    long countApplicationsByUserId(Long userId);
}
