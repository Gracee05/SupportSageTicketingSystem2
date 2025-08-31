package com.example.SupportSageTicketingSystem.dto;

public class TechnicianGroupMembershipDTO {
    private Long id;
    private Long userID;
    private Long groupID;

    // Default constructor
    public TechnicianGroupMembershipDTO() {}

    // Constructor with parameters
    public TechnicianGroupMembershipDTO(Long id, Long userID, Long groupID) {
        this.id = id;
        this.userID = userID;
        this.groupID = groupID;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserID() {
        return userID;
    }

    public void setUserID(Long userID) {
        this.userID = userID;
    }

    public Long getGroupID() {
        return groupID;
    }

    public void setGroupID(Long groupID) {
        this.groupID = groupID;
    }
}
