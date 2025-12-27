package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;

@Service
public class JobPositionServiceImpl implements JobPositionService {

    @Autowired
    private JobPositionRepository repo;

    @Override
    public JobPosition addJobPosition(JobPosition jobPosition) {
        return repo.save(jobPosition);
    }

    @Override
    public List<JobPosition> getAllJobPositions() {
        return repo.findAll();
    }

    @Override
    public JobPosition getJobPositionById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public JobPosition updateJobPosition(int id, JobPosition jobPosition) {
        JobPosition existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setPositionTitle(jobPosition.getPositionTitle());
        existing.setDescription(jobPosition.getDescription());
        existing.setLocation(jobPosition.getLocation());
        existing.setExperienceRequired(jobPosition.getExperienceRequired());
        existing.setOpenings(jobPosition.getOpenings());

        return repo.save(existing);
    }

    @Override
    public List<JobPosition> searchJobPositions(String keyword) {
        return repo.findByPositionTitleContaining(keyword);
    }

    @Override
    public Page<JobPosition> getAllJobPositions(Pageable pageable) {
        return repo.findAll(pageable);
    }
}
