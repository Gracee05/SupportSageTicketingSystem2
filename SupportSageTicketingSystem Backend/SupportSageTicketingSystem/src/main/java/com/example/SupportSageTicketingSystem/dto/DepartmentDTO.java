package com.example.SupportSageTicketingSystem.dto;

public class DepartmentDTO {
    private Long departmentID;
    private String departmentName;

    // Default constructor
    public DepartmentDTO() {}

    // Constructor with parameters
    public DepartmentDTO(Long departmentID, String departmentName) {
        this.departmentID = departmentID;
        this.departmentName = departmentName;
    }

    // Getters and Setters
    public Long getDepartmentID() {
        return departmentID;
    }

    public void setDepartmentID(Long departmentID) {
        this.departmentID = departmentID;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
