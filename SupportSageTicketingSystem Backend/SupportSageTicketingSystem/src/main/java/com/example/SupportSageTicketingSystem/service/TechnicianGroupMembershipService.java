package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.TechnicianGroupMembershipDTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.TechnicianGroupMembership;
import com.example.SupportSageTicketingSystem.model.TechnicianGroup;
import com.example.SupportSageTicketingSystem.model.User;
import com.example.SupportSageTicketingSystem.repository.TechnicianGroupMembershipRepository;
import com.example.SupportSageTicketingSystem.repository.TechnicianGroupRepository;
import com.example.SupportSageTicketingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TechnicianGroupMembershipService {

    @Autowired
    private TechnicianGroupMembershipRepository membershipRepository;

    @Autowired
    private TechnicianGroupRepository groupRepository;

    @Autowired
    private UserRepository userRepository;

    // Create Membership
    public TechnicianGroupMembershipDTO createMembership(TechnicianGroupMembershipDTO membershipDTO) {
        // Validate that user exists
        User user = userRepository.findById(membershipDTO.getUserID())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + membershipDTO.getUserID()));
        
        // Validate that group exists
        TechnicianGroup group = groupRepository.findById(membershipDTO.getGroupID())
                .orElseThrow(() -> new ResourceNotFoundException("Technician Group not found with ID: " + membershipDTO.getGroupID()));
        
        // Check if membership already exists
        if (membershipRepository.existsByUserUserIDAndTechnicianGroupGroupID(membershipDTO.getUserID(), membershipDTO.getGroupID())) {
            throw new RuntimeException("User is already a member of this group");
        }
        
        TechnicianGroupMembership membership = new TechnicianGroupMembership();
        membership.setUser(user);
        membership.setTechnicianGroup(group);
        
        TechnicianGroupMembership savedMembership = membershipRepository.save(membership);
        return convertToDTO(savedMembership);
    }

    // Get Membership by ID
    public TechnicianGroupMembershipDTO getMembershipById(Long id) {
        TechnicianGroupMembership membership = membershipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership not found with ID: " + id));
        return convertToDTO(membership);
    }

    // Get All Memberships
    public List<TechnicianGroupMembershipDTO> getAllMemberships() {
        List<TechnicianGroupMembership> memberships = membershipRepository.findAll();
        return memberships.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Memberships by Group ID
    public List<TechnicianGroupMembershipDTO> getMembershipsByGroupId(Long groupID) {
        List<TechnicianGroupMembership> memberships = membershipRepository.findByTechnicianGroupGroupID(groupID);
        return memberships.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Memberships by User ID
    public List<TechnicianGroupMembershipDTO> getMembershipsByUserId(Long userID) {
        List<TechnicianGroupMembership> memberships = membershipRepository.findByUserUserID(userID);
        return memberships.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Delete Membership
    public void deleteMembership(Long id) {
        if (!membershipRepository.existsById(id)) {
            throw new ResourceNotFoundException("Membership not found with ID: " + id);
        }
        membershipRepository.deleteById(id);
    }

    // Helper method to convert Entity to DTO
    private TechnicianGroupMembershipDTO convertToDTO(TechnicianGroupMembership membership) {
        return new TechnicianGroupMembershipDTO(
            membership.getId(),
            membership.getUser().getUserID(),
            membership.getTechnicianGroup().getGroupID()
        );
    }
}
