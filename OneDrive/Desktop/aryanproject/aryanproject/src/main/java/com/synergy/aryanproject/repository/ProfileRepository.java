package com.synergy.aryanproject.repository;

import com.synergy.aryanproject.entity.Profile;
import com.synergy.aryanproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile , Long> {


    Optional<Profile> findByApplicant(User user);

}
