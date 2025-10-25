package com.synergy.aryanproject.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="profile")
@Entity
public class Profile {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")          // foreign key to User.id
    private User applicant;

    private String resumeFileAddress;

    private String skills;

    private String education;

    private String experience;

    private String name;

    private String email;

    private String phone;





}
