package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.service.JobPositionService;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {

    @Autowired
    private JobPositionService service;

    @PostMapping
    public ResponseEntity<JobPosition> addJobPosition(
            @RequestBody JobPosition jobPosition) {

        JobPosition saved = service.addJobPosition(jobPosition);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobPosition>> getAllJobPositions() {

        List<JobPosition> list = service.getAllJobPositions();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getJobPositionById(
            @PathVariable int id) {

        JobPosition jobPosition = service.getJobPositionById(id);
        return new ResponseEntity<>(jobPosition, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> updateJobPosition(
            @PathVariable int id,
            @RequestBody JobPosition jobPosition) {

        JobPosition updated = service.updateJobPosition(id, jobPosition);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPosition>> searchJobPositions(
            @PathVariable String keyword) {

        List<JobPosition> list = service.searchJobPositions(keyword);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
