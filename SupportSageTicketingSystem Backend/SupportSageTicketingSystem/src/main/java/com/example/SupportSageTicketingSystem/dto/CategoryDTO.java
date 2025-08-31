package com.example.SupportSageTicketingSystem.dto;

public class CategoryDTO {
    private Long categoryID;
    private String categoryName;
    private String description;
    private Long departmentID;

    // Default constructor
    public CategoryDTO() {}

    // Constructor with parameters
    public CategoryDTO(Long categoryID, String categoryName, String description, Long departmentID) {
        this.categoryID = categoryID;
        this.categoryName = categoryName;
        this.description = description;
        this.departmentID = departmentID;
    }

    // Getters and Setters
    public Long getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(Long categoryID) {
        this.categoryID = categoryID;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getDepartmentID() {
        return departmentID;
    }

    public void setDepartmentID(Long departmentID) {
        this.departmentID = departmentID;
    }

}
