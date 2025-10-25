package com.synergy.aryanproject.dto;


import com.synergy.aryanproject.entity.User;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class JobDTO {

    private String title;
    private String description;
    private LocalDateTime postedOn;
    private int totalApplications;
    private String companyName;
    private User postedBy;
}
