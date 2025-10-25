package com.synergy.aryanproject.service;

import com.synergy.aryanproject.entity.Application;
import com.synergy.aryanproject.entity.Job;
import com.synergy.aryanproject.entity.User;
import com.synergy.aryanproject.repository.ApplicationRepository;
import com.synergy.aryanproject.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class JobService {



    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicationRepository applicationRepository;


    public Job createJob(Job job, User admin) {
        job.setPostedBy(admin);
        return jobRepository.save(job);
    }


    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }


    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);
    }



    public Job updateJob(Job job) {
        return jobRepository.save(job);
    }



    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }



    public Map<String, Object> getJobDetails(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        List<Application> applicants = applicationRepository.findByJobId(jobId);

        Map<String, Object> response = new HashMap<>();
        response.put("job", job);
        response.put("applicants", applicants);

        return response;
    }

}
