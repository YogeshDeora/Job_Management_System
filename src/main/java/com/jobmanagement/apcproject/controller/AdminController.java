package com.jobmanagement.apcproject.controller;

import com.jobmanagement.apcproject.model.Application;
import com.jobmanagement.apcproject.model.Job;
import com.jobmanagement.apcproject.model.User;
import com.jobmanagement.apcproject.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ---------------- Users ----------------

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return adminService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public Optional<User> getUserById(@PathVariable Long id) {
        return adminService.getUserById(id);
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return adminService.createUser(user);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
    }

    // ---------------- Vendors ----------------

    @GetMapping("/vendors")
    public List<User> getAllVendors() {
        return adminService.getAllVendors();
    }

    @PostMapping("/vendors")
    public User createVendor(@RequestBody User vendor) {
        return adminService.createVendor(vendor);
    }

    // ---------------- Jobs ----------------

    @GetMapping("/jobs")
    public List<Job> getAllJobs() {
        return adminService.getAllJobs();
    }

    @GetMapping("/jobs/{id}")
    public Optional<Job> getJobById(@PathVariable Long id) {
        return adminService.getJobById(id);
    }

    @PostMapping("/jobs")
    public Job createJob(@RequestBody Job job) {
        return adminService.createJob(job);
    }

    @DeleteMapping("/jobs/{id}")
    public void deleteJob(@PathVariable Long id) {
        adminService.deleteJob(id);
    }

    // ---------------- Applications ----------------

    @GetMapping("/applications")
    public List<Application> getAllApplications() {
        return adminService.getAllApplications();
    }

    @GetMapping("/applications/{id}")
    public Optional<Application> getApplicationById(@PathVariable Long id) {
        return adminService.getApplicationById(id);
    }

    @DeleteMapping("/applications/{id}")
    public void deleteApplication(@PathVariable Long id) {
        adminService.deleteApplication(id);
    }
}
