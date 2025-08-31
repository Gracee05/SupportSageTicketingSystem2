package com.example.SupportSageTicketingSystem.dto;

import java.time.LocalDateTime;

public class SLADTO {
    private Long slaID;
    private String slaName;
    private LocalDateTime responseTime;
    private LocalDateTime resolutionTime;
    private String description;

    // Default constructor
    public SLADTO() {}

    // Constructor with parameters
    public SLADTO(Long slaID, String slaName, LocalDateTime responseTime, LocalDateTime resolutionTime, String description) {
        this.slaID = slaID;
        this.slaName = slaName;
        this.responseTime = responseTime;
        this.resolutionTime = resolutionTime;
        this.description = description;
    }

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
