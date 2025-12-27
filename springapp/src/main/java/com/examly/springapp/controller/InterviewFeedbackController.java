package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackService;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {

    @Autowired
    private InterviewFeedbackService service;

    @PostMapping
    public ResponseEntity<InterviewFeedback> add(@RequestBody InterviewFeedback feedback) {
        return new ResponseEntity<>(service.addFeedback(feedback), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAll() {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getById(@PathVariable int id) {
        return new ResponseEntity<>(service.getById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> update(
            @PathVariable int id,
            @RequestBody InterviewFeedback feedback) {
        return new ResponseEntity<>(service.update(id, feedback), HttpStatus.OK);
    }

    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<InterviewFeedback>> getByApplication(
            @PathVariable int applicationId) {
        return new ResponseEntity<>(service.getByApplication(applicationId), HttpStatus.OK);
    }
}
