package com.synergy.aryanproject.repository;

import com.synergy.aryanproject.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByJobId(Long jobId);
    List<Application> findByUser_Id(Long userId);
}
