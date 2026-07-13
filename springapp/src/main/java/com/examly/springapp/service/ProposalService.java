package com.examly.springapp.service;

import com.examly.springapp.exception.ConflictException;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Proposal;
import com.examly.springapp.repository.ProjectRepository;
import com.examly.springapp.repository.ProposalRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProposalService {

    @Autowired
    private ProposalRepository proposalRepository;

    @Autowired
    private ProjectRepository projectRepository;

    public Proposal submitProposal(Proposal proposal) {


        if (!projectRepository.existsById(proposal.getProjectId())) {
            throw new ResourceNotFoundException(
                    "Project not found with ID: " + proposal.getProjectId());
        }

        
        if (proposalRepository.existsByProjectIdAndFreelancerId(
                proposal.getProjectId(),
                proposal.getFreelancerId())) {

            throw new ConflictException(
                    "You have already submitted a proposal for this project");
        }

        return proposalRepository.save(proposal);
    }

    public Optional<Proposal> getProposalById(Long id) {
        return proposalRepository.findById(id);
    }
}