package com.jobmanagement.apcproject.controller;

import com.jobmanagement.apcproject.model.Application;
import com.jobmanagement.apcproject.model.Job;
import com.jobmanagement.apcproject.model.Role;
import com.jobmanagement.apcproject.model.User;
import com.jobmanagement.apcproject.repository.RoleRepository;
import com.jobmanagement.apcproject.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ----------------- CRUD -----------------

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }


    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }


    @GetMapping("/{id}")
    public Optional<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }


    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }


    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    // ----------------- Role-based queries -----------------


    @GetMapping("/u")
    public List<User> getUsersByRole() {

        return userService.getUsersByRole();
    }

    @GetMapping("/email/{email}")
    public Optional<User> getUserByEmail(@PathVariable String email) {
        return userService.getUserByEmail(email);
    }

    // ----------------- Business logic -----------------

    @GetMapping("/jobs")
    public List<Job> viewAllJobs() {
        return userService.viewAllJobs();
    }

    @GetMapping("/jobs/{id}")
    public Optional<Job> viewJobById(@PathVariable Long id) {
        return userService.viewJobById(id);
    }

    @PostMapping("/apply/{userId}/{jobId}")
    public ResponseEntity<Application> applyForJob(
            @PathVariable Long userId,
            @PathVariable Long jobId) {

        Application application = userService.applyForJob(userId, jobId);
        return ResponseEntity.ok(application);
    }
}
