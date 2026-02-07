package com.jobmanagement.apcproject.controller;

import com.jobmanagement.apcproject.model.Job;
import com.jobmanagement.apcproject.model.User;
import com.jobmanagement.apcproject.service.VendorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/vendors")
public class VendorController {

    private final VendorService vendorService;

    public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    // ---------------- Vendor Management ----------------


    @PostMapping
    public ResponseEntity<User> createVendor(@RequestBody User vendor) {
        return ResponseEntity.ok(vendorService.createVendor(vendor));
    }

    @GetMapping("/{email}")
    public ResponseEntity<User> getVendorById(@PathVariable String email) {
        Optional<User> vendor = vendorService.getVendorByEmail(email);
        return vendor.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<User> getAllVendors() {
        return vendorService.getAllVendors();
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateVendor(@PathVariable Long id, @RequestBody User vendor) {
        return ResponseEntity.ok(vendorService.updateVendor(id, vendor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVendor(@PathVariable Long id) {
        vendorService.deleteVendor(id);
        return ResponseEntity.ok("Vendor deleted successfully");
    }

    // ---------------- Job Management for Vendor ----------------

    @GetMapping("/{vendorId}/jobs")
    public List<Job> getAllJobsByVendor(@PathVariable Long vendorId) {
        return vendorService.getAllJobsByVendor(vendorId);
    }

    @GetMapping("/{vendorId}/jobs/{jobId}")
    public ResponseEntity<Job> getJobById(@PathVariable Long vendorId, @PathVariable Long jobId) {
        Optional<Job> job = vendorService.getJobById(vendorId, jobId);
        return job.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{vendorId}/jobs")
    public ResponseEntity<Job> createJob(@PathVariable Long vendorId, @RequestBody Job job) {
        User vendor = new User();
        vendor.setUserId(vendorId);  // attach vendor ID to job
        job.setVendor(vendor);
        return ResponseEntity.ok(vendorService.createJob(job));
    }

    @PutMapping("/{vendorId}/jobs/{jobId}")
    public ResponseEntity<Job> updateJob(
            @PathVariable Long vendorId,
            @PathVariable Long jobId,
            @RequestBody Job job) {
        return ResponseEntity.ok(vendorService.updateJob(vendorId, jobId, job));
    }

    @DeleteMapping("/{vendorId}/jobs/{jobId}")
    public ResponseEntity<String> deleteJob(@PathVariable Long vendorId, @PathVariable Long jobId) {
        vendorService.deleteJob(vendorId, jobId);
        return ResponseEntity.ok("Job deleted successfully");
    }
}
