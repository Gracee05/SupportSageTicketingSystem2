package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.CategoryDTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.Category;
import com.example.SupportSageTicketingSystem.repository.CategoryRepository;
import com.example.SupportSageTicketingSystem.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    // Create Category
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setCategoryName(categoryDTO.getCategoryName());
        category.setDescription(categoryDTO.getDescription());
        category.setDepartment(
            departmentRepository.findById(categoryDTO.getDepartmentID())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + categoryDTO.getDepartmentID()))
        );
        
        Category savedCategory = categoryRepository.save(category);
        return convertToDTO(savedCategory);
    }

    // Get Category by ID
    public CategoryDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        return convertToDTO(category);
    }

    // Get All Categories
    public List<CategoryDTO> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CategoryDTO> getCategoriesByDepartment(Long departmentId) {
        var department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));
        return categoryRepository.findByDepartment(department).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }



    // Update Category
    public CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        
        existingCategory.setCategoryName(categoryDTO.getCategoryName());
        existingCategory.setDescription(categoryDTO.getDescription());
        if (categoryDTO.getDepartmentID() != null) {
            existingCategory.setDepartment(
                departmentRepository.findById(categoryDTO.getDepartmentID())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + categoryDTO.getDepartmentID()))
            );
        }
        
        Category updatedCategory = categoryRepository.save(existingCategory);
        return convertToDTO(updatedCategory);
    }

    // Delete Category
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found with ID: " + id);
        }
        categoryRepository.deleteById(id);
    }

    // Helper method to convert Entity to DTO
    private CategoryDTO convertToDTO(Category category) {
        return new CategoryDTO(
            category.getCategoryID(),
            category.getCategoryName(),
            category.getDescription(),
            category.getDepartment() != null ? category.getDepartment().getDepartmentID() : null
        );
    }
}
