package com.jobmanagement.apcproject.service.imp;

import com.jobmanagement.apcproject.model.Application;
import com.jobmanagement.apcproject.model.Job;
import com.jobmanagement.apcproject.model.Role;
import com.jobmanagement.apcproject.model.User;
import com.jobmanagement.apcproject.repository.ApplicationRepository;
import com.jobmanagement.apcproject.repository.JobRepository;
import com.jobmanagement.apcproject.repository.RoleRepository;
import com.jobmanagement.apcproject.repository.UserRepository;
import com.jobmanagement.apcproject.service.UserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;
    private final RoleRepository roleRepository;

    public UserServiceImpl(UserRepository userRepository,
                           JobRepository jobRepository,
                           ApplicationRepository applicationRepository,
                           RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
        this.roleRepository = roleRepository;
    }

    // ----------------- CRUD -----------------

    @Override
    public User createUser(User user) {
        Role userRole = roleRepository.findByRoleName("USER")
                .orElseThrow(() -> new RuntimeException("Default role USER not found in DB"));


        user.setRole(userRole);
        return userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(Long id, User user) {
        return userRepository.findById(id).map(existing -> {
            if (user.getUsername() != null) {
                existing.setUsername(user.getUsername());
            }
            if (user.getEmail() != null) {
                existing.setEmail(user.getEmail());
            }
            if (user.getPassword() != null) {
                existing.setPassword(user.getPassword());
            }

            // we do not update createdAt, it stays fixed
            return userRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("User not found with id " + id));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // ----------------- Business logic -----------------

    @Override
    public List<Job> viewAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Optional<Job> viewJobById(Long id) {
        return jobRepository.findById(id);
    }

    @Override
    public Application applyForJob(Long userId, Long jobId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + jobId));

        Application application = new Application();
        application.setApplicant(user);
        application.setJob(job);
        application.setAppliedAt(LocalDateTime.now());
        application.setStatus("PENDING");

        return applicationRepository.save(application);
    }

    // ----------------- Custom methods -----------------

    @Override
    public List<User> getUsersByRole() {
        Role role = roleRepository.findByRoleName("USER")
                .orElseThrow(() -> new RuntimeException("Default role USER not found in DB"));
        // roleName = "USER" or "ADMIN" etc.
        return userRepository.findByRole(role);
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
