package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.TechnicianGroupMembership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TechnicianGroupMembershipRepository extends JpaRepository<TechnicianGroupMembership, Long> {
    
    // Find memberships by group ID
    List<TechnicianGroupMembership> findByTechnicianGroupGroupID(Long groupID);
    
    // Find memberships by user ID
    List<TechnicianGroupMembership> findByUserUserID(Long userID);
    
    // Find specific membership by user and group
    Optional<TechnicianGroupMembership> findByUserUserIDAndTechnicianGroupGroupID(Long userID, Long groupID);
    
    // Check if user is member of specific group
    boolean existsByUserUserIDAndTechnicianGroupGroupID(Long userID, Long groupID);
}
