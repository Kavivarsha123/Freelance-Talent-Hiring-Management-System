package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.Date;

@Entity
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Proposal ID is required")
    private Long proposalId;

    @NotNull(message = "Start date is required")
    @Future(message = "Start date must be a future date")
    @Temporal(TemporalType.DATE)
    private Date startDate;

    @NotBlank(message = "Payment terms are required")
    @Pattern(
        regexp = "Milestone|Hourly|Fixed",
        message = "Payment terms must be Milestone, Hourly or Fixed"
    )
    private String paymentTerms;

    public Contract() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProposalId() {
        return proposalId;
    }

    public void setProposalId(Long proposalId) {
        this.proposalId = proposalId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public String getPaymentTerms() {
        return paymentTerms;
    }

    public void setPaymentTerms(String paymentTerms) {
        this.paymentTerms = paymentTerms;
    }
}