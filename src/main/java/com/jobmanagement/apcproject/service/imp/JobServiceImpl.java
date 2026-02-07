package com.jobmanagement.apcproject.service.imp;

import com.jobmanagement.apcproject.model.Job;
import com.jobmanagement.apcproject.repository.JobRepository;
import com.jobmanagement.apcproject.service.JobService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository){
        this.jobRepository = jobRepository;
    }

    @Override
    public List<Job> getAllJobs() { return jobRepository.findAll(); }

    @Override
    public Optional<Job> getJobById(Long id) { return jobRepository.findById(id); }

    @Override
    public Job createJob(Job job) { return jobRepository.save(job); }

    @Override
    public Job updateJob(Long id, Job job) {
        job.setJobId(id);
        return jobRepository.save(job);
    }

    @Override
    public void deleteJob(Long id) { jobRepository.deleteById(id); }
}
