package com.example.SupportSageTicketingSystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "slas")
public class SLA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long slaID;

    @Column(nullable = false, unique = true)
    private String slaName;

    @Column(nullable = false)
    private LocalDateTime responseTime;

    @Column(nullable = false)
    private LocalDateTime resolutionTime;

    @Column(length = 500)
    private String description;

    // Getters and Setters
    public Long getSlaID() {
        return slaID;
    }

    public void setSlaID(Long slaID) {
        this.slaID = slaID;
    }

    public String getSlaName() {
        return slaName;
    }

    public void setSlaName(String slaName) {
        this.slaName = slaName;
    }

    public LocalDateTime getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(LocalDateTime responseTime) {
        this.responseTime = responseTime;
    }

    public LocalDateTime getResolutionTime() {
        return resolutionTime;
    }

    public void setResolutionTime(LocalDateTime resolutionTime) {
        this.resolutionTime = resolutionTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
