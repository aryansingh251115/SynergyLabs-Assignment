package com.synergy.aryanproject.service;


import com.synergy.aryanproject.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public Object getApplicantData(Long applicantId) {
        return applicationRepository.findByUser_Id(applicantId);
    }
}

