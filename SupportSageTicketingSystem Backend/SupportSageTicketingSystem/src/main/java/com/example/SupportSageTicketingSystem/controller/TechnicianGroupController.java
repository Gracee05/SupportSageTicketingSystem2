package com.example.SupportSageTicketingSystem.controller;

import com.example.SupportSageTicketingSystem.dto.TechnicianGroupDTO;
import com.example.SupportSageTicketingSystem.service.TechnicianGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/technician-groups")
@CrossOrigin(origins = "*")
public class TechnicianGroupController {

    @Autowired
    private TechnicianGroupService technicianGroupService;

    // Create Technician Group
    @PostMapping
    public ResponseEntity<TechnicianGroupDTO> createTechnicianGroup(@RequestBody TechnicianGroupDTO groupDTO) {
        try {
            // Check if group with same name already exists
            if (technicianGroupService.existsByGroupName(groupDTO.getGroupName())) {
                return new ResponseEntity<>(HttpStatus.CONFLICT); // 409 Conflict
            }
            
            TechnicianGroupDTO createdGroup = technicianGroupService.createTechnicianGroup(groupDTO);
            return new ResponseEntity<>(createdGroup, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Get Technician Group by ID
    @GetMapping("/{id}")
    public ResponseEntity<TechnicianGroupDTO> getTechnicianGroupById(@PathVariable Long id) {
        try {
            TechnicianGroupDTO group = technicianGroupService.getTechnicianGroupById(id);
            return new ResponseEntity<>(group, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Get All Technician Groups
    @GetMapping
    public ResponseEntity<List<TechnicianGroupDTO>> getAllTechnicianGroups() {
        try {
            List<TechnicianGroupDTO> groups = technicianGroupService.getAllTechnicianGroups();
            return new ResponseEntity<>(groups, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Update Technician Group
    @PutMapping("/{id}")
    public ResponseEntity<TechnicianGroupDTO> updateTechnicianGroup(@PathVariable Long id, @RequestBody TechnicianGroupDTO groupDTO) {
        try {
            TechnicianGroupDTO updatedGroup = technicianGroupService.updateTechnicianGroup(id, groupDTO);
            return new ResponseEntity<>(updatedGroup, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete Technician Group
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTechnicianGroup(@PathVariable Long id) {
        try {
            technicianGroupService.deleteTechnicianGroup(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Add members to group
    @PostMapping("/{id}/members")
    public ResponseEntity<Void> addMembersToGroup(@PathVariable Long id, @RequestBody Set<Long> userIDs) {
        try {
            technicianGroupService.addMembersToGroup(id, userIDs);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Remove member from group
    @DeleteMapping("/{groupId}/members/{userId}")
    public ResponseEntity<Void> removeMemberFromGroup(@PathVariable Long groupId, @PathVariable Long userId) {
        try {
            technicianGroupService.removeMemberFromGroup(groupId, userId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Get group members
    @GetMapping("/{id}/members")
    public ResponseEntity<Set<Long>> getGroupMembers(@PathVariable Long id) {
        try {
            Set<Long> memberIDs = technicianGroupService.getGroupMembers(id);
            return new ResponseEntity<>(memberIDs, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
