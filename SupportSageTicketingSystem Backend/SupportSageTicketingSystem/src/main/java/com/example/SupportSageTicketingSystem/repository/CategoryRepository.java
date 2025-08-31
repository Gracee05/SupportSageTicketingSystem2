package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.Category;
import com.example.SupportSageTicketingSystem.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByDepartment(Department department);
}
