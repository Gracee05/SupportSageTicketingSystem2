package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.UserDTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.User;
import com.example.SupportSageTicketingSystem.model.Role;
import com.example.SupportSageTicketingSystem.model.Department;
import com.example.SupportSageTicketingSystem.repository.UserRepository;
import com.example.SupportSageTicketingSystem.repository.RoleRepository;
import com.example.SupportSageTicketingSystem.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    // Create User
    public UserDTO createUser(UserDTO userDTO) {
        // Validate that role exists
        Role role = roleRepository.findById(userDTO.getRoleID())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + userDTO.getRoleID()));
        
        // Validate that department exists
        Department department = departmentRepository.findById(userDTO.getDepartmentID())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + userDTO.getDepartmentID()));
        
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setEmail(userDTO.getEmail());
        user.setRole(role);
        user.setIsActive(userDTO.getIsActive() != null ? userDTO.getIsActive() : true);
        user.setDepartment(department);
        
        User savedUser = userRepository.save(user);
        return convertToDTO(savedUser);
    }

    // Get User by ID
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        return convertToDTO(user);
    }

    // Get All Users
    public List<UserDTO> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Users by Role Name
    public List<UserDTO> getUsersByRole(String roleName) {
        List<User> users = userRepository.findAll().stream()
                .filter(u -> u.getRole() != null && roleName.equalsIgnoreCase(u.getRole().getRoleName()))
                .collect(Collectors.toList());
        return users.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // Update User
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        
        // Validate that role exists if being updated
        if (userDTO.getRoleID() != null) {
            Role role = roleRepository.findById(userDTO.getRoleID())
                    .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + userDTO.getRoleID()));
            existingUser.setRole(role);
        }
        
        // Validate that department exists if being updated
        if (userDTO.getDepartmentID() != null) {
            Department department = departmentRepository.findById(userDTO.getDepartmentID())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + userDTO.getDepartmentID()));
            existingUser.setDepartment(department);
        }
        
        // Update other fields
        if (userDTO.getUsername() != null) {
            existingUser.setUsername(userDTO.getUsername());
        }
        if (userDTO.getPassword() != null) {
            existingUser.setPassword(userDTO.getPassword());
        }
        if (userDTO.getFirstName() != null) {
            existingUser.setFirstName(userDTO.getFirstName());
        }
        if (userDTO.getLastName() != null) {
            existingUser.setLastName(userDTO.getLastName());
        }
        if (userDTO.getEmail() != null) {
            existingUser.setEmail(userDTO.getEmail());
        }
        if (userDTO.getIsActive() != null) {
            existingUser.setIsActive(userDTO.getIsActive());
        }
        
        User updatedUser = userRepository.save(existingUser);
        return convertToDTO(updatedUser);
    }

    // Delete User
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with ID: " + id);
        }
        userRepository.deleteById(id);
    }

    // Helper method to convert Entity to DTO
    private UserDTO convertToDTO(User user) {
        return new UserDTO(
            user.getUserID(),
            user.getUsername(),
            user.getPassword(),
            user.getFirstName(),
            user.getLastName(),
            user.getEmail(),
            user.getRole().getRoleID(),
            user.getIsActive(),
            user.getDepartment().getDepartmentID()
        );
    }
}
