package com.jobmanagement.apcproject.controller;

import com.jobmanagement.apcproject.model.Application;
import com.jobmanagement.apcproject.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // ----------------- CRUD -----------------

    // Get all applications
    @GetMapping
    public List<Application> getAllApplications() {
        return applicationService.getAllApplications();
    }

    // Get application by ID
    @GetMapping("/{id}")
    public ResponseEntity<Application> getApplicationById(@PathVariable Long id) {
        Optional<Application> application = applicationService.getApplicationById(id);
        return application.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Create new application
    @PostMapping
    public Application createApplication(@RequestBody Application application) {
        return applicationService.createApplication(application);
    }

    // Delete application
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteApplication(@PathVariable Long id) {
        applicationService.deleteApplication(id);
        return ResponseEntity.ok("Application deleted successfully");
    }

    // ----------------- User-specific -----------------

    // Get all applications of a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Application>> getApplicationsByUser(@PathVariable Long userId) {
        List<Application> applications = applicationService.getApplicationsByUserId(userId);
        if (applications.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(applications);
    }

    // Count applications of a user
    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> countApplicationsByUser(@PathVariable Long userId) {
        long count = applicationService.countApplicationsByUserId(userId);
        return ResponseEntity.ok(count);
    }

    // ----------------- Extra: Update Status -----------------
    @PutMapping("/{id}/status")
    public ResponseEntity<Application> updateApplicationStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        Optional<Application> optionalApp = applicationService.getApplicationById(id);
//        if (optionalApp.isEmpty()) {
//            return ResponseEntity.notFound().build();
//        }

        Application app = optionalApp.get();
        app.setStatus(status.toUpperCase()); // e.g. PENDING, ACCEPTED, REJECTED
        return ResponseEntity.ok(applicationService.createApplication(app)); // save updated app
    }
}
