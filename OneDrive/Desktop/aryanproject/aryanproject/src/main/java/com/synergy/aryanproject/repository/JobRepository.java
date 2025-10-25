package com.synergy.aryanproject.repository;

import com.synergy.aryanproject.entity.Job;
import com.synergy.aryanproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByPostedBy(User user);

}
