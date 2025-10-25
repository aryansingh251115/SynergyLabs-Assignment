package com.synergy.aryanproject.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;



    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    private String resumeUrl;
    private String extractedName;
    private String extractedEmail;
    private String extractedSkills;

    private String status = "PENDING";

}
