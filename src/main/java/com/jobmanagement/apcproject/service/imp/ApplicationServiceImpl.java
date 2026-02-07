package com.jobmanagement.apcproject.service.imp;

import com.jobmanagement.apcproject.model.Application;
import com.jobmanagement.apcproject.model.User;
import com.jobmanagement.apcproject.repository.ApplicationRepository;
import com.jobmanagement.apcproject.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;

    @Autowired
    public ApplicationServiceImpl(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    @Override
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    @Override
    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }

    @Override
    public Application createApplication(Application application) {
        // default values already set in model constructor
        return applicationRepository.save(application);
    }

    @Override
    public void deleteApplication(Long id) {
        if (applicationRepository.existsById(id)) {
            applicationRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Application with id " + id + " not found");
        }
    }

    @Override
    public List<Application> getApplicationsByUser(User applicant) {
        return applicationRepository.findByApplicant(applicant);
    }

    @Override
    public List<Application> getApplicationsByUserId(Long userId) {
        return applicationRepository.findByApplicant_UserId(userId);
    }

    @Override
    public long countApplicationsByUserId(Long userId) {
        return applicationRepository.countByApplicant_UserId(userId);
    }
}

