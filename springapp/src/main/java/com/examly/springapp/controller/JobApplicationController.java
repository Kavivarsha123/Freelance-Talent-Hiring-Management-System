package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.JobApplicationService;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {

    @Autowired
    private JobApplicationService service;

    @PostMapping
    public ResponseEntity<JobApplication> addJobApplication(
            @RequestBody(required = false) JobApplication jobApplication) {

        if (jobApplication == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        JobApplication saved = service.addJobApplication(jobApplication);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobApplication>> getAllJobApplications() {

        List<JobApplication> list = service.getAllJobApplications();
        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getJobApplicationById(@PathVariable int id) {

        JobApplication jobApplication = service.getJobApplicationById(id);
        if (jobApplication == null) {
            return new ResponseEntity<>(
                    "Job application not found",
                    HttpStatus.NOT_FOUND
            );
        }

        return new ResponseEntity<>(jobApplication, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> updateJobApplication(
            @PathVariable int id,
            @RequestBody JobApplication jobApplication) {

        JobApplication updated = service.updateJobApplication(id, jobApplication);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobApplication(@PathVariable int id) {

        service.deleteJobApplication(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
