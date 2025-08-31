package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    
    // Find role by name
    Optional<Role> findByRoleName(String roleName);
    
    // Check if role exists by name
    boolean existsByRoleName(String roleName);
}
