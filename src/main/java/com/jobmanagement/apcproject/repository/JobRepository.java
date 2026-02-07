package com.jobmanagement.apcproject.repository;


import com.jobmanagement.apcproject.model.Job;
import com.jobmanagement.apcproject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByVendor(User vendor);
}
