package com.jobmanagement.apcproject.service.imp;
import com.jobmanagement.apcproject.repository.*;
import com.jobmanagement.apcproject.service.AdminService;
import com.jobmanagement.apcproject.service.VendorService;
import com.jobmanagement.apcproject.model.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public AdminServiceImpl(UserRepository userRepository, RoleRepository roleRepository,
                            JobRepository jobRepository, ApplicationRepository applicationRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
    }

    // ---- User & Vendor ----
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll().stream()
                .filter(u -> u.getRole().getRoleName().equalsIgnoreCase("USER"))
                .collect(Collectors.toList());
    }

    @Override
    public List<User> getAllVendors() {
        return userRepository.findAll().stream()
                .filter(u -> u.getRole().getRoleName().equalsIgnoreCase("VENDOR"))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public User createUser(User user){
        if(userRepository.findByEmail(user.getEmail()) != null)
            throw new RuntimeException("Email exists");

        Role role = roleRepository.findByRoleName("USER").orElseThrow(() -> new RuntimeException("Default role USER not found in DB"));
        user.setRole(role);
        return userRepository.save(user);
    }

    @Override
    public User createVendor(User vendor){
        if(userRepository.findByEmail(vendor.getEmail()) != null)
            throw new RuntimeException("Email exists");

        Role role = roleRepository.findByRoleName("VENDOR").orElseThrow(() -> new RuntimeException("Default role Vender not found in DB"));
        vendor.setRole(role);
        return userRepository.save(vendor);
    }

    // ---- Jobs ----
    @Override
    public List<Job> getAllJobs() { return jobRepository.findAll(); }
    @Override
    public Optional<Job> getJobById(Long id) { return jobRepository.findById(id); }
    @Override
    public Job createJob(Job job) { return jobRepository.save(job); }

    // ---- Applications ----
    @Override
    public List<Application> getAllApplications() { return applicationRepository.findAll(); }
    @Override
    public Optional<Application> getApplicationById(Long id) { return applicationRepository.findById(id); }

    // ---- Delete operations ----
    @Override
    public void deleteUser(Long id) { userRepository.deleteById(id); }
    @Override
    public void deleteJob(Long id) { jobRepository.deleteById(id); }
    @Override
    public void deleteApplication(Long id) { applicationRepository.deleteById(id); }
}