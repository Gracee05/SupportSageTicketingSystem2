package com.example.SupportSageTicketingSystem.dto;

public class RoleDTO {
    private Long roleID;
    private String roleName;
    private String description;

    // Default constructor
    public RoleDTO() {}

    // Constructor with parameters
    public RoleDTO(Long roleID, String roleName, String description) {
        this.roleID = roleID;
        this.roleName = roleName;
        this.description = description;
    }

    // Getters and Setters
    public Long getRoleID() {
        return roleID;
    }

    public void setRoleID(Long roleID) {
        this.roleID = roleID;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
