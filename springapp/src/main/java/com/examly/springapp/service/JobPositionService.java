package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.JobPosition;

public interface JobPositionService {

    JobPosition addJobPosition(JobPosition jobPosition);

    List<JobPosition> getAllJobPositions();

    JobPosition getJobPositionById(int id);

    JobPosition updateJobPosition(int id, JobPosition jobPosition);

    List<JobPosition> searchJobPositions(String keyword);

    Page<JobPosition> getAllJobPositions(Pageable pageable);
}
