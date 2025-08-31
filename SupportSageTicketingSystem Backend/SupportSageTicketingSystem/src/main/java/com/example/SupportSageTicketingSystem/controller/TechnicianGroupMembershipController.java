package com.example.SupportSageTicketingSystem.controller;

import com.example.SupportSageTicketingSystem.dto.TechnicianGroupMembershipDTO;
import com.example.SupportSageTicketingSystem.service.TechnicianGroupMembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/technician-group-memberships")
@CrossOrigin(origins = "*")
public class TechnicianGroupMembershipController {

    @Autowired
    private TechnicianGroupMembershipService membershipService;

    // Create Membership
    @PostMapping
    public ResponseEntity<TechnicianGroupMembershipDTO> createMembership(@RequestBody TechnicianGroupMembershipDTO membershipDTO) {
        try {
            TechnicianGroupMembershipDTO createdMembership = membershipService.createMembership(membershipDTO);
            return new ResponseEntity<>(createdMembership, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Get Membership by ID
    @GetMapping("/{id}")
    public ResponseEntity<TechnicianGroupMembershipDTO> getMembershipById(@PathVariable Long id) {
        try {
            TechnicianGroupMembershipDTO membership = membershipService.getMembershipById(id);
            return new ResponseEntity<>(membership, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Get All Memberships
    @GetMapping
    public ResponseEntity<List<TechnicianGroupMembershipDTO>> getAllMemberships() {
        try {
            List<TechnicianGroupMembershipDTO> memberships = membershipService.getAllMemberships();
            return new ResponseEntity<>(memberships, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get Memberships by Group ID
    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<TechnicianGroupMembershipDTO>> getMembershipsByGroupId(@PathVariable Long groupId) {
        try {
            List<TechnicianGroupMembershipDTO> memberships = membershipService.getMembershipsByGroupId(groupId);
            return new ResponseEntity<>(memberships, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Get Memberships by User ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TechnicianGroupMembershipDTO>> getMembershipsByUserId(@PathVariable Long userId) {
        try {
            List<TechnicianGroupMembershipDTO> memberships = membershipService.getMembershipsByUserId(userId);
            return new ResponseEntity<>(memberships, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete Membership
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMembership(@PathVariable Long id) {
        try {
            membershipService.deleteMembership(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
