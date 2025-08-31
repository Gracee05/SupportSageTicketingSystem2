package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.RoleDTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.Role;
import com.example.SupportSageTicketingSystem.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    // Create Role
    public RoleDTO createRole(RoleDTO roleDTO) {
        Role role = new Role();
        role.setRoleName(roleDTO.getRoleName());
        role.setDescription(roleDTO.getDescription());
        
        Role savedRole = roleRepository.save(role);
        return convertToDTO(savedRole);
    }

    // Get Role by ID
    public RoleDTO getRoleById(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + id));
        return convertToDTO(role);
    }

    // Get Role by Name
    public RoleDTO getRoleByName(String roleName) {
        Role role = roleRepository.findByRoleName(roleName)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with name: " + roleName));
        return convertToDTO(role);
    }

    // Get All Roles
    public List<RoleDTO> getAllRoles() {
        List<Role> roles = roleRepository.findAll();
        return roles.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Update Role
    public RoleDTO updateRole(Long id, RoleDTO roleDTO) {
        Role existingRole = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + id));
        
        existingRole.setRoleName(roleDTO.getRoleName());
        existingRole.setDescription(roleDTO.getDescription());
        
        Role updatedRole = roleRepository.save(existingRole);
        return convertToDTO(updatedRole);
    }

    // Delete Role
    public void deleteRole(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Role not found with ID: " + id);
        }
        roleRepository.deleteById(id);
    }

    // Check if Role exists by name
    public boolean existsByRoleName(String roleName) {
        return roleRepository.existsByRoleName(roleName);
    }

    // Helper method to convert Entity to DTO
    private RoleDTO convertToDTO(Role role) {
        return new RoleDTO(
            role.getRoleID(),
            role.getRoleName(),
            role.getDescription()
        );
    }
}
