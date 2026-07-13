package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.Date;
import java.util.List;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 5, message = "Title must contain at least 5 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Column(length = 1000)
    private String description;

    @NotNull(message = "Minimum budget is required")
    @DecimalMin(value = "10.0", message = "Minimum budget must be at least 10")
    private Double minBudget;

    @NotNull(message = "Maximum budget is required")
    @DecimalMin(value = "10.0", message = "Maximum budget must be at least 10")
    private Double maxBudget;

    @NotNull(message = "Deadline is required")
    @Future(message = "Deadline must be a future date")
    @Temporal(TemporalType.DATE)
    private Date deadline;

    @NotEmpty(message = "Skills are required")
    @ElementCollection
    private List<String> skills;

    @NotNull(message = "Client ID is required")
    private Long clientId;

    public Project() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getMinBudget() {
        return minBudget;
    }

    public void setMinBudget(Double minBudget) {
        this.minBudget = minBudget;
    }

    public Double getMaxBudget() {
        return maxBudget;
    }

    public void setMaxBudget(Double maxBudget) {
        this.maxBudget = maxBudget;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}