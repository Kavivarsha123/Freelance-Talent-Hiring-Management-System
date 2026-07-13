package com.examly.springapp.controller;

import com.examly.springapp.model.Contract;
import com.examly.springapp.service.ContractService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/contracts")
@CrossOrigin(origins = "*")
public class ContractController {

    @Autowired
    private ContractService contractService;

    
    @PostMapping
    public ResponseEntity<Contract> createContract(@Valid @RequestBody Contract contract) {

        Contract savedContract = contractService.createContract(contract);

        return new ResponseEntity<>(savedContract, HttpStatus.CREATED);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<?> getContractById(@PathVariable Long id) {

        Optional<Contract> contract = contractService.getContractById(id);

        if (contract.isPresent()) {
            return ResponseEntity.ok(contract.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", "Contract not found with ID: " + id));
    }
}