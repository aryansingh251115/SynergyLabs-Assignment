package com.synergy.aryanproject.controller;

import com.synergy.aryanproject.entity.User;
import com.synergy.aryanproject.repository.UserRepository;
import com.synergy.aryanproject.service.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    @Autowired
    private UserRepository userRepository;

    private static final String API_URL = "https://api.apilayer.com/resume_parser/upload";


    @Value("${resume.api.key}")
    private String API_KEY;

    @PostMapping("/uploadResume")
    public ResponseEntity<?> uploadResume(@RequestParam("file") MultipartFile file,
                                          @AuthenticationPrincipal CustomUserDetails userDetails) {
        try {
            User applicant = userRepository.findById(userDetails.getId()).orElse(null);
            if (applicant == null) {
                return ResponseEntity.status(404).body("User not found");
            }

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.set("apikey", API_KEY);

            HttpEntity<byte[]> requestEntity = new HttpEntity<>(file.getBytes(), headers);

            ResponseEntity<Map> response = restTemplate.exchange(
                    API_URL,
                    HttpMethod.POST,
                    requestEntity,
                    Map.class
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Map<String, Object> parsedData = response.getBody();


                applicant.setProfileHeadline(parsedData.toString());
                userRepository.save(applicant);

                Map<String, Object> result = new HashMap<>();
                result.put("message", "Resume processed successfully");
                result.put("parsedData", parsedData);

                return ResponseEntity.ok(result);
            } else {
                return ResponseEntity.status(response.getStatusCode()).body("API Error: " + response.getBody());
            }

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}
