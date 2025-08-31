package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.TechnicianGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TechnicianGroupRepository extends JpaRepository<TechnicianGroup, Long> {
    
    // Find group by name
    Optional<TechnicianGroup> findByGroupName(String groupName);
    
    // Check if group exists by name
    boolean existsByGroupName(String groupName);
}
