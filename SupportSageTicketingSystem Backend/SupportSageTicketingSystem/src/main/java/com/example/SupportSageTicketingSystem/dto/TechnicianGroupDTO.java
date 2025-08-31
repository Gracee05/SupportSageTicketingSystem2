package com.example.SupportSageTicketingSystem.dto;

import java.util.Set;

public class TechnicianGroupDTO {
    private Long groupID;
    private String groupName;
    private Set<Long> memberUserIDs;

    // Default constructor
    public TechnicianGroupDTO() {}

    // Constructor with parameters
    public TechnicianGroupDTO(Long groupID, String groupName, Set<Long> memberUserIDs) {
        this.groupID = groupID;
        this.groupName = groupName;
        this.memberUserIDs = memberUserIDs;
    }

    // Getters and Setters
    public Long getGroupID() {
        return groupID;
    }

    public void setGroupID(Long groupID) {
        this.groupID = groupID;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public Set<Long> getMemberUserIDs() {
        return memberUserIDs;
    }

    public void setMemberUserIDs(Set<Long> memberUserIDs) {
        this.memberUserIDs = memberUserIDs;
    }
}
