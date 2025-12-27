package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    @Autowired
    private JobApplicationRepository repo;

    @Override
    public JobApplication addJobApplication(JobApplication jobApplication) {
        return repo.save(jobApplication);
    }

    @Override
    public List<JobApplication> getAllJobApplications() {
        return repo.findAll();
    }

    @Override
    public JobApplication getJobApplicationById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public JobApplication updateJobApplication(int id, JobApplication jobApplication) {

        JobApplication existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setCoverLetter(jobApplication.getCoverLetter());
        existing.setResumeUrl(jobApplication.getResumeUrl());
        existing.setStatus(jobApplication.getStatus());
        existing.setPriority(jobApplication.getPriority());

        return repo.save(existing);
    }

    @Override
    public void deleteJobApplication(int id) {
        repo.deleteById(id);
    }
}
