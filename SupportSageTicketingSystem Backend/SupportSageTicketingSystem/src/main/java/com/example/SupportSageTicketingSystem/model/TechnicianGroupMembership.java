package com.example.SupportSageTicketingSystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "technician_group_membership")
public class TechnicianGroupMembership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "group_id", nullable = false)
    private TechnicianGroup technicianGroup;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public TechnicianGroup getTechnicianGroup() {
        return technicianGroup;
    }

    public void setTechnicianGroup(TechnicianGroup technicianGroup) {
        this.technicianGroup = technicianGroup;
    }
}
