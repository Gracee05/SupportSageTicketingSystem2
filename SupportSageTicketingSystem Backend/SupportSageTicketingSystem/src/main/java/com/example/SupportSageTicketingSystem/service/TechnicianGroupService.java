package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.TechnicianGroupDTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.TechnicianGroup;
import com.example.SupportSageTicketingSystem.model.TechnicianGroupMembership;
import com.example.SupportSageTicketingSystem.model.User;
import com.example.SupportSageTicketingSystem.repository.TechnicianGroupRepository;
import com.example.SupportSageTicketingSystem.repository.TechnicianGroupMembershipRepository;
import com.example.SupportSageTicketingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TechnicianGroupService {

    @Autowired
    private TechnicianGroupRepository technicianGroupRepository;

    @Autowired
    private TechnicianGroupMembershipRepository membershipRepository;

    @Autowired
    private UserRepository userRepository;

    // Create Technician Group
    public TechnicianGroupDTO createTechnicianGroup(TechnicianGroupDTO groupDTO) {
        TechnicianGroup group = new TechnicianGroup();
        group.setGroupName(groupDTO.getGroupName());
        
        TechnicianGroup savedGroup = technicianGroupRepository.save(group);
        
        // Add members if specified
        if (groupDTO.getMemberUserIDs() != null && !groupDTO.getMemberUserIDs().isEmpty()) {
            addMembersToGroup(savedGroup.getGroupID(), groupDTO.getMemberUserIDs());
        }
        
        return convertToDTO(savedGroup);
    }

    // Get Technician Group by ID
    public TechnicianGroupDTO getTechnicianGroupById(Long id) {
        TechnicianGroup group = technicianGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Technician Group not found with ID: " + id));
        return convertToDTO(group);
    }

    // Get All Technician Groups
    public List<TechnicianGroupDTO> getAllTechnicianGroups() {
        List<TechnicianGroup> groups = technicianGroupRepository.findAll();
        return groups.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Update Technician Group
    public TechnicianGroupDTO updateTechnicianGroup(Long id, TechnicianGroupDTO groupDTO) {
        TechnicianGroup existingGroup = technicianGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Technician Group not found with ID: " + id));
        
        existingGroup.setGroupName(groupDTO.getGroupName());
        
        TechnicianGroup updatedGroup = technicianGroupRepository.save(existingGroup);
        return convertToDTO(updatedGroup);
    }

    // Delete Technician Group
    public void deleteTechnicianGroup(Long id) {
        if (!technicianGroupRepository.existsById(id)) {
            throw new ResourceNotFoundException("Technician Group not found with ID: " + id);
        }
        technicianGroupRepository.deleteById(id);
    }

    // Add members to group
    public void addMembersToGroup(Long groupID, Set<Long> userIDs) {
        TechnicianGroup group = technicianGroupRepository.findById(groupID)
                .orElseThrow(() -> new ResourceNotFoundException("Technician Group not found with ID: " + groupID));
        
        for (Long userID : userIDs) {
            User user = userRepository.findById(userID)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userID));
            
            // Check if membership already exists
            if (!membershipRepository.existsByUserUserIDAndTechnicianGroupGroupID(userID, groupID)) {
                TechnicianGroupMembership membership = new TechnicianGroupMembership();
                membership.setUser(user);
                membership.setTechnicianGroup(group);
                membershipRepository.save(membership);
            }
        }
    }

    // Remove member from group
    public void removeMemberFromGroup(Long groupID, Long userID) {
        TechnicianGroupMembership membership = membershipRepository
                .findByUserUserIDAndTechnicianGroupGroupID(userID, groupID)
                .orElseThrow(() -> new ResourceNotFoundException("Membership not found"));
        
        membershipRepository.delete(membership);
    }

    // Get group members
    public Set<Long> getGroupMembers(Long groupID) {
        List<TechnicianGroupMembership> memberships = membershipRepository.findByTechnicianGroupGroupID(groupID);
        return memberships.stream()
                .map(membership -> membership.getUser().getUserID())
                .collect(Collectors.toSet());
    }

    // Add this method to check if group name exists
    public boolean existsByGroupName(String groupName) {
        return technicianGroupRepository.existsByGroupName(groupName);
    }

    // Helper method to convert Entity to DTO
    private TechnicianGroupDTO convertToDTO(TechnicianGroup group) {
        Set<Long> memberIDs = getGroupMembers(group.getGroupID());
        return new TechnicianGroupDTO(
            group.getGroupID(),
            group.getGroupName(),
            memberIDs
        );
    }
}
