package com.examly.springapp.repository;

import com.examly.springapp.model.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProposalRepository extends JpaRepository<Proposal, Long> {

    boolean existsByProjectIdAndFreelancerId(Long projectId, Long freelancerId);

}