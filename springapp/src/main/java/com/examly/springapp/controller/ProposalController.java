package com.examly.springapp.controller;

import com.examly.springapp.model.Proposal;
import com.examly.springapp.service.ProposalService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/proposals")
@CrossOrigin(origins = "*")
public class ProposalController {

    @Autowired
    private ProposalService proposalService;

    
    @PostMapping
    public ResponseEntity<Proposal> submitProposal(@Valid @RequestBody Proposal proposal) {

        Proposal savedProposal = proposalService.submitProposal(proposal);

        return new ResponseEntity<>(savedProposal, HttpStatus.CREATED);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<?> getProposalById(@PathVariable Long id) {

        Optional<Proposal> proposal = proposalService.getProposalById(id);

        if (proposal.isPresent()) {
            return ResponseEntity.ok(proposal.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(java.util.Map.of("message", "Proposal not found with ID: " + id));
    }
}