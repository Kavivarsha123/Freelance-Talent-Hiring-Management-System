package com.examly.springapp.service;

import com.examly.springapp.exception.ConflictException;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Contract;
import com.examly.springapp.repository.ContractRepository;
import com.examly.springapp.repository.ProposalRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ContractService {

    @Autowired
    private ContractRepository contractRepository;

    @Autowired
    private ProposalRepository proposalRepository;

    public Contract createContract(Contract contract) {

        
        if (!proposalRepository.existsById(contract.getProposalId())) {
            throw new ResourceNotFoundException(
                    "Proposal not found with ID: " + contract.getProposalId());
        }

    
        if (contractRepository.existsByProposalId(contract.getProposalId())) {
            throw new ConflictException(
                    "Contract already exists for this proposal");
        }

        return contractRepository.save(contract);
    }

    public Optional<Contract> getContractById(Long id) {
        return contractRepository.findById(id);
    }
}