package com.jobmanagement.apcproject.service.imp;
import com.jobmanagement.apcproject.repository.*;
import com.jobmanagement.apcproject.service.VendorService;
import com.jobmanagement.apcproject.model.*;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class VendorServiceImpl implements VendorService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JobRepository jobRepository;

    public VendorServiceImpl(UserRepository userRepository, RoleRepository roleRepository,
                             JobRepository jobRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.jobRepository = jobRepository;
    }

    // ---- Vendor Management ----
    @Override
    public User createVendor(User vendor) {

        Role role = roleRepository.findByRoleName("VENDOR").orElseThrow(() -> new RuntimeException("Default role vendor not found in DB"));
        if(role == null) throw new RuntimeException("Role not found");
        vendor.setRole(role);
        return userRepository.save(vendor);
    }

    @Override
    public Optional<User> getVendorByEmail(String email) {
        Optional<User> vendor = userRepository.findByEmail(email);
        if(vendor.isPresent() && vendor.get().getRole().getRoleName().equalsIgnoreCase("VENDOR")){
            return vendor;
        }
        return Optional.empty();
    }

    @Override
    public List<User> getAllVendors() {
        return userRepository.findAll().stream()
                .filter(u -> u.getRole().getRoleName().equalsIgnoreCase("VENDOR"))
                .collect(Collectors.toList());
    }

    @Override
    public User updateVendor(Long id, User vendor) {
        vendor.setUserId(id);
        return userRepository.save(vendor);
    }

    @Override
    public void deleteVendor(Long id) {
        userRepository.deleteById(id);
    }

    // ---- Job Management for Vendor ----
    @Override
    public List<Job> getAllJobsByVendor(Long vendorId) {
        return jobRepository.findAll().stream()
                .filter(j -> j.getVendor().getUserId().equals(vendorId))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Job> getJobById(Long vendorId, Long jobId) {
        Optional<Job> job = jobRepository.findById(jobId);
        if(job.isPresent() && job.get().getVendor().getUserId().equals(vendorId)){
            return job;
        }
        return Optional.empty();
    }

    @Override
    public Job createJob(Job job) {
        Long vendorId = job.getVendor().getUserId();
        User vendor = userRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        if(!vendor.getRole().getRoleName().equalsIgnoreCase("VENDOR"))
            throw new RuntimeException("User is not a vendor");

        job.setVendor(vendor);
        return jobRepository.save(job);
    }

    @Override
    public Job updateJob(Long vendorId, Long jobId, Job job) {
        Job existing = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if(!existing.getVendor().getUserId().equals(vendorId))
            throw new RuntimeException("Unauthorized");

        job.setJobId(jobId);
        job.setVendor(existing.getVendor());
        return jobRepository.save(job);
    }

    @Override
    public void deleteJob(Long vendorId, Long jobId) {
        Job existing = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if(!existing.getVendor().getUserId().equals(vendorId))
            throw new RuntimeException("Unauthorized");

        jobRepository.deleteById(jobId);
    }
}
