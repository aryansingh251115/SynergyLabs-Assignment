package com.synergy.aryanproject.controller;

import com.synergy.aryanproject.entity.User;
import com.synergy.aryanproject.repository.UserRepository;
import com.synergy.aryanproject.service.ApplicationService;
import com.synergy.aryanproject.service.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ApplicationService applicationService;


    @GetMapping("/applicant/{applicant_id}")
    public ResponseEntity<?> getApplicantData(@PathVariable Long applicant_id,
                                              @AuthenticationPrincipal CustomUserDetails userDetails) {

        User admin = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!admin.getUserType().name().equals("ADMIN")) {
            return ResponseEntity.status(403).body("Only admins can access applicant data");
        }

        Object applicantData = applicationService.getApplicantData(applicant_id);
        if (applicantData == null) {
            return ResponseEntity.status(404).body("Applicant data not found");
        }

        return ResponseEntity.ok(applicantData);
    }



    @GetMapping("/applicants")
    public ResponseEntity<?> getAllApplicants(@AuthenticationPrincipal CustomUserDetails userDetails) {
        User admin = userRepository.findById(userDetails.getId()).orElse(null);
        if (admin == null || !admin.getUserType().name().equals("ADMIN")) {
            return ResponseEntity.status(403).body("Only admins can access this");
        }



        List<User> applicants = userRepository.findAll()
                .stream()
                .filter(u -> u.getUserType().name().equals("APPLICANT"))
                .toList();

        return ResponseEntity.ok(applicants);
    }
}
