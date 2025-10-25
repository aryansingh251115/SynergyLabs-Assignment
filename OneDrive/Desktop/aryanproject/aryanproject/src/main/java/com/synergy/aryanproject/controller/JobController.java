package com.synergy.aryanproject.controller;

import com.synergy.aryanproject.entity.Job;
import com.synergy.aryanproject.entity.User;
import com.synergy.aryanproject.repository.UserRepository;
import com.synergy.aryanproject.service.CustomUserDetails;
import com.synergy.aryanproject.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/admin")
public class JobController {

    @Autowired
    private JobService jobService;

    @Autowired
    private UserRepository userRepository;



    @PostMapping("/job")
    public ResponseEntity<?> createJob(@RequestBody Job job,
                                       @AuthenticationPrincipal CustomUserDetails userDetails) {
        User admin = userRepository.findById(userDetails.getId()).get();

        if (!admin.getUserType().name().equals("ADMIN")) {
            return ResponseEntity.status(403).body("Only admins can post jobs");
        }

        jobService.createJob(job, admin);
        return ResponseEntity.ok("Job posted successfully");
    }



    @GetMapping("/all")
    public ResponseEntity<?> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }


    @GetMapping("/job/{jobId}")
    public ResponseEntity<?> getJobDetails(@PathVariable Long jobId,
                                           @AuthenticationPrincipal CustomUserDetails userDetails) {
        User admin = userRepository.findById(userDetails.getId()).orElse(null);

        if (admin == null || !admin.getUserType().name().equals("ADMIN")) {
            return ResponseEntity.status(403).body("Only admins can access job details");
        }

        return ResponseEntity.ok(jobService.getJobDetails(jobId));
    }

}
