package com.example.SupportSageTicketingSystem.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "technician_groups")
public class TechnicianGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long groupID;

    @Column(nullable = false, unique = true)
    private String groupName;

    @OneToMany(mappedBy = "technicianGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<TechnicianGroupMembership> technicianGroupMemberships;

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

    public Set<TechnicianGroupMembership> getTechnicianGroupMemberships() {
        return technicianGroupMemberships;
    }

    public void setTechnicianGroupMemberships(Set<TechnicianGroupMembership> technicianGroupMemberships) {
        this.technicianGroupMemberships = technicianGroupMemberships;
    }
}
