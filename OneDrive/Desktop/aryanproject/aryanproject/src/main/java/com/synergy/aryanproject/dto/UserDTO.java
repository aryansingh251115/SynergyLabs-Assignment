package com.synergy.aryanproject.dto;

import lombok.Data;

@Data
public class UserDTO {
    private String name;
    private String email;
    private String address;
    private String userType;
    private String password;
    private String profileHeadline;
}
