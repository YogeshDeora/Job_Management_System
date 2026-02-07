package com.jobmanagement.apcproject.repository;

import com.jobmanagement.apcproject.model.Application;
import com.jobmanagement.apcproject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByApplicant(User applicant);
    List<Application> findByApplicant_UserId(Long userId);
    long countByApplicant_UserId(Long userId);
}
