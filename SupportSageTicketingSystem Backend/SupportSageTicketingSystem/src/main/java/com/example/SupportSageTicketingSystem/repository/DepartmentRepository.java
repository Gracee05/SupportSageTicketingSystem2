package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
