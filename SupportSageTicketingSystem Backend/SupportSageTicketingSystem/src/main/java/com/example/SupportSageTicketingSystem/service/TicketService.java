package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.TicketCreationDTO;
import com.example.SupportSageTicketingSystem.dto.TicketResponseDTO;
import com.example.SupportSageTicketingSystem.dto.TicketUpdateDTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.Category;
import com.example.SupportSageTicketingSystem.model.Department;
import com.example.SupportSageTicketingSystem.model.Priority;
import com.example.SupportSageTicketingSystem.model.SLA;
import com.example.SupportSageTicketingSystem.model.Status;
import com.example.SupportSageTicketingSystem.model.Ticket;
import com.example.SupportSageTicketingSystem.model.TicketHistory;
import com.example.SupportSageTicketingSystem.model.User;
import com.example.SupportSageTicketingSystem.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.HashMap;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final SLARepository slaRepository;
    private final DepartmentRepository departmentRepository;
    private final TicketHistoryRepository ticketHistoryRepository;

    public TicketService(TicketRepository ticketRepository, UserRepository userRepository, CategoryRepository categoryRepository,
                         SLARepository slaRepository,
                         DepartmentRepository departmentRepository, TicketHistoryRepository ticketHistoryRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.slaRepository = slaRepository;
        this.departmentRepository = departmentRepository;
        this.ticketHistoryRepository = ticketHistoryRepository;
    }

    @Transactional
    public TicketResponseDTO createTicket(TicketCreationDTO ticketCreationDTO) {
        // Validate and retrieve related entities
        User requester = userRepository.findById(ticketCreationDTO.getRequesterId())
                .orElseThrow(() -> new ResourceNotFoundException("Requester not found with ID: " + ticketCreationDTO.getRequesterId()));
        Category category = categoryRepository.findById(ticketCreationDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + ticketCreationDTO.getCategoryId()));
        Department department = departmentRepository.findById(ticketCreationDTO.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + ticketCreationDTO.getDepartmentId()));

        // Auto-assign priority based on keywords in subject and description
        Priority priority = determinePriority(ticketCreationDTO.getSubject(), ticketCreationDTO.getDescription());
        
        // Auto-assign status
        Status status = Status.NEW;
        
        // Auto-assign SLA based on priority
        SLA sla = determineSLA(priority);

        // Auto-assign technician using enhanced round-robin logic
        User assignedTech = assignTechnician(department, category);

        // Create new Ticket
        Ticket ticket = new Ticket();
        ticket.setSubject(ticketCreationDTO.getSubject());
        ticket.setDescription(ticketCreationDTO.getDescription());
        ticket.setDueDate(ticketCreationDTO.getDueDate());
        ticket.setRequester(requester);
        ticket.setCategory(category);
        ticket.setPriority(priority);
        ticket.setStatus(status);
        ticket.setSla(sla);
        ticket.setDepartment(department);
        if (assignedTech != null) {
            ticket.setTechnician(assignedTech);
        }

        // Save ticket
        Ticket savedTicket = ticketRepository.save(ticket);

        // Log ticket creation
        logTicketHistory(savedTicket, requester, "creation", null, "Ticket created");

        return new TicketResponseDTO(savedTicket);
    }

    /**
     * Determine priority based on keywords in subject and description
     */
    private Priority determinePriority(String subject, String description) {
        String combinedText = (subject + " " + description).toLowerCase();
        
        // High priority keywords
        if (combinedText.contains("urgent") || combinedText.contains("critical") || 
            combinedText.contains("emergency") || combinedText.contains("down") ||
            combinedText.contains("broken") || combinedText.contains("not working") ||
            combinedText.contains("cannot access") || combinedText.contains("system down")) {
            return Priority.HIGH;
        }
        
        // Medium priority keywords
        if (combinedText.contains("issue") || combinedText.contains("problem") ||
            combinedText.contains("slow") || combinedText.contains("difficulty") ||
            combinedText.contains("request") || combinedText.contains("need help")) {
            return Priority.MEDIUM;
        }
        
        // Default to medium priority
        return Priority.MEDIUM;
    }

    /**
     * Determine SLA based on priority
     */
    private SLA determineSLA(Priority priority) {
        try {
            // Get all SLAs and find one that matches the priority
            var slas = slaRepository.findAll();
            if (slas.isEmpty()) {
                // If no SLAs are configured, create a default one
                return createDefaultSLA(priority);
            }
            
            // First, try to find a matching SLA by priority name
            var matchingSLA = slas.stream()
                    .filter(sla -> sla.getSlaName().toLowerCase().contains(priority.getName().toLowerCase()))
                    .findFirst();
            
            if (matchingSLA.isPresent()) {
                return matchingSLA.get();
            }
            
            // If no matching SLA found, try to find any existing SLA
            var anySLA = slas.stream().findFirst();
            if (anySLA.isPresent()) {
                return anySLA.get();
            }
            
            // Only create default SLA if absolutely no SLAs exist
            return createDefaultSLA(priority);
        } catch (Exception e) {
            // If there's an error, try to find any existing SLA first
            try {
                var anySLA = slaRepository.findAll().stream().findFirst();
                if (anySLA.isPresent()) {
                    return anySLA.get();
                }
            } catch (Exception ex) {
                // Ignore this exception and proceed to create default
            }
            
            // Last resort: create a default SLA
            return createDefaultSLA(priority);
        }
    }
    
    /**
     * Create a default SLA when none is configured
     */
    private SLA createDefaultSLA(Priority priority) {
        // Check if a default SLA for this priority already exists
        String defaultSlaName = "Default " + priority.getName() + " SLA";
        
        // Try to find existing default SLA
        var existingSLA = slaRepository.findAll().stream()
                .filter(sla -> sla.getSlaName().equals(defaultSlaName))
                .findFirst();
        
        if (existingSLA.isPresent()) {
            return existingSLA.get();
        }
        
        // Create new default SLA only if one doesn't exist
        SLA defaultSLA = new SLA();
        defaultSLA.setSlaName(defaultSlaName);
        defaultSLA.setResponseTime(LocalDateTime.now().plusHours(8)); // 8 hours response
        defaultSLA.setResolutionTime(LocalDateTime.now().plusHours(48)); // 48 hours resolution
        defaultSLA.setDescription("Auto-generated default SLA for " + priority.getName() + " priority tickets");
        
        // Save the default SLA
        return slaRepository.save(defaultSLA);
    }

    /**
     * Enhanced technician assignment using round-robin with load balancing
     */
    private User assignTechnician(Department department, Category category) {
        try {
            // Get active technicians in the department
            var technicians = userRepository.findAll().stream()
                    .filter(u -> u.getIsActive() != null && u.getIsActive())
                    .filter(u -> u.getDepartment().getDepartmentID().equals(department.getDepartmentID()))
                    .filter(u -> u.getRole() != null && "TECHNICIAN".equalsIgnoreCase(u.getRole().getRoleName()))
                    .toList();

            if (technicians.isEmpty()) {
                return null;
            }

            // Calculate workload for each technician
            var technicianWorkloads = technicians.stream()
                    .map(tech -> {
                        long activeTickets = ticketRepository.countByTechnician(tech);
                        return new TechnicianWorkload(tech, activeTickets);
                    })
                    .sorted((a, b) -> Long.compare(a.activeTickets, b.activeTickets))
                    .toList();

            // Return the technician with the least workload
            return technicianWorkloads.get(0).technician;
        } catch (Exception e) {
            // Log the error but don't fail ticket creation
            return null;
        }
    }

    /**
     * Helper class for technician workload calculation
     */
    private static class TechnicianWorkload {
        final User technician;
        final long activeTickets;

        TechnicianWorkload(User technician, long activeTickets) {
            this.technician = technician;
            this.activeTickets = activeTickets;
        }
    }

    @Transactional(readOnly = true)
    public Optional<TicketResponseDTO> getTicketById(Long id) {
        return ticketRepository.findById(id).map(TicketResponseDTO::new);
    }

    @Transactional(readOnly = true)
    public Page<TicketResponseDTO> getAllTickets(Pageable pageable) {
        return ticketRepository.findAll(pageable).map(TicketResponseDTO::new);
    }

    @Transactional
    public TicketResponseDTO updateTicket(Long id, TicketUpdateDTO ticketUpdateDTO, Long updaterId) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + id));

        User updater = userRepository.findById(updaterId)
                .orElseThrow(() -> new ResourceNotFoundException("Updater user not found with ID: " + updaterId));

        // Track changes for history
        if (ticketUpdateDTO.getSubject() != null && !ticketUpdateDTO.getSubject().equals(ticket.getSubject())) {
            logTicketHistory(ticket, updater, "subject", ticket.getSubject(), ticketUpdateDTO.getSubject());
            ticket.setSubject(ticketUpdateDTO.getSubject());
        }
        if (ticketUpdateDTO.getDescription() != null && !ticketUpdateDTO.getDescription().equals(ticket.getDescription())) {
            logTicketHistory(ticket, updater, "description", ticket.getDescription(), ticketUpdateDTO.getDescription());
            ticket.setDescription(ticketUpdateDTO.getDescription());
        }
        if (ticketUpdateDTO.getDueDate() != null && !ticketUpdateDTO.getDueDate().equals(ticket.getDueDate())) {
            logTicketHistory(ticket, updater, "dueDate", ticket.getDueDate().toString(), ticketUpdateDTO.getDueDate().toString());
            ticket.setDueDate(ticketUpdateDTO.getDueDate());
        }

        if (ticketUpdateDTO.getTechnicianId() != null) {
            User newTechnician = userRepository.findById(ticketUpdateDTO.getTechnicianId())
                    .orElseThrow(() -> new ResourceNotFoundException("Technician not found with ID: " + ticketUpdateDTO.getTechnicianId()));
            if (ticket.getTechnician() == null || !newTechnician.getUserID().equals(ticket.getTechnician().getUserID())) {
                String oldTechnician = (ticket.getTechnician() != null) ? ticket.getTechnician().getUsername() : "null";
                logTicketHistory(ticket, updater, "technician", oldTechnician, newTechnician.getUsername());
                ticket.setTechnician(newTechnician);
            }
        }
        if (ticketUpdateDTO.getCategoryId() != null) {
            Category newCategory = categoryRepository.findById(ticketUpdateDTO.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + ticketUpdateDTO.getCategoryId()));
            if (!newCategory.getCategoryID().equals(ticket.getCategory().getCategoryID())) {
                logTicketHistory(ticket, updater, "category", ticket.getCategory().getCategoryName(), newCategory.getCategoryName());
                ticket.setCategory(newCategory);
            }
        }
        if (ticketUpdateDTO.getPriorityId() != null) {
            Priority newPriority = Priority.fromId(ticketUpdateDTO.getPriorityId());
            if (!newPriority.getId().equals(ticket.getPriority().getId())) {
                logTicketHistory(ticket, updater, "priority", ticket.getPriority().getName(), newPriority.getName());
                ticket.setPriority(newPriority);
            }
        }
        if (ticketUpdateDTO.getStatusId() != null) {
            Status newStatus = Status.fromId(ticketUpdateDTO.getStatusId());
            if (!newStatus.getId().equals(ticket.getStatus().getId())) {
                logTicketHistory(ticket, updater, "status", ticket.getStatus().getName(), newStatus.getName());
                ticket.setStatus(newStatus);
            }
        }
        if (ticketUpdateDTO.getSlaId() != null) {
            SLA newSla = slaRepository.findById(ticketUpdateDTO.getSlaId())
                    .orElseThrow(() -> new ResourceNotFoundException("SLA not found with ID: " + ticketUpdateDTO.getSlaId()));
            if (!newSla.getSlaID().equals(ticket.getSla().getSlaID())) {
                logTicketHistory(ticket, updater, "sla", ticket.getSla().getSlaName(), newSla.getSlaName());
                ticket.setSla(newSla);
            }
        }
        if (ticketUpdateDTO.getDepartmentId() != null) {
            Department newDepartment = departmentRepository.findById(ticketUpdateDTO.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + ticketUpdateDTO.getDepartmentId()));
            if (!newDepartment.getDepartmentID().equals(ticket.getDepartment().getDepartmentID())) {
                logTicketHistory(ticket, updater, "department", ticket.getDepartment().getDepartmentName(), newDepartment.getDepartmentName());
                ticket.setDepartment(newDepartment);
            }
        }

        Ticket updatedTicket = ticketRepository.save(ticket);
        return new TicketResponseDTO(updatedTicket);
    }

    /**
     * Get all filter options for the frontend dropdowns
     */
    @Transactional(readOnly = true)
    public Map<String, Object> getFilterOptions() {
        Map<String, Object> options = new HashMap<>();
        
        // Get all departments
        options.put("departments", departmentRepository.findAll());
        
        // Get all categories
        options.put("categories", categoryRepository.findAll());
        
        // Get all priorities
        options.put("priorities", Arrays.asList(Priority.values()));
        
        // Get all statuses
        options.put("statuses", Arrays.asList(Status.values()));
        
        // Get all active technicians
        List<User> technicians = userRepository.findAll().stream()
                .filter(u -> u.getIsActive() != null && u.getIsActive())
                .filter(u -> u.getRole() != null && "TECHNICIAN".equalsIgnoreCase(u.getRole().getRoleName()))
                .toList();
        options.put("technicians", technicians);
        
        return options;
    }

    @Transactional
    public void deleteTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + id));
        ticketRepository.delete(ticket);
    }

    @Transactional(readOnly = true)
    public Page<TicketResponseDTO> getTicketsByRequester(Long requesterId, Pageable pageable) {
        return ticketRepository.findByRequesterUserID(requesterId, pageable).map(TicketResponseDTO::new);
    }

    @Transactional(readOnly = true)
    public Page<TicketResponseDTO> getTicketsByTechnician(Long technicianId, Pageable pageable) {
        return ticketRepository.findByTechnicianUserID(technicianId, pageable).map(TicketResponseDTO::new);
    }

    @Transactional(readOnly = true)
    public Page<TicketResponseDTO> getTicketsByStatus(String status, Pageable pageable) {
        Status statusEnum = Status.valueOf(status.toUpperCase());
        return ticketRepository.findByStatus(statusEnum, pageable).map(TicketResponseDTO::new);
    }

    @Transactional(readOnly = true)
    public Page<TicketResponseDTO> getTicketsByPriority(String priority, Pageable pageable) {
        Priority priorityEnum = Priority.valueOf(priority.toUpperCase());
        return ticketRepository.findByPriority(priorityEnum, pageable).map(TicketResponseDTO::new);
    }

    @Transactional(readOnly = true)
    public Page<TicketResponseDTO> searchTickets(String query, String status, String priority, 
                                                Long categoryId, Long departmentId, Pageable pageable) {
        Status statusEnum = null;
        Priority priorityEnum = null;
        
        if (status != null && !status.isEmpty()) {
            try {
                statusEnum = Status.valueOf(status.toUpperCase());
            } catch (IllegalArgumentException e) {
                // Invalid status, will be ignored
            }
        }
        
        if (priority != null && !priority.isEmpty()) {
            try {
                priorityEnum = Priority.valueOf(priority.toUpperCase());
            } catch (IllegalArgumentException e) {
                // Invalid priority, will be ignored
            }
        }
        
        return ticketRepository.searchTickets(query, statusEnum, priorityEnum, categoryId, departmentId, pageable)
                .map(TicketResponseDTO::new);
    }

    @Transactional
    public TicketResponseDTO updateTicketStatus(Long id, String status, Long updaterId) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + id));
        
        User updater = userRepository.findById(updaterId)
                .orElseThrow(() -> new ResourceNotFoundException("Updater user not found with ID: " + updaterId));
        
        Status newStatus = Status.valueOf(status.toUpperCase());
        if (!newStatus.getId().equals(ticket.getStatus().getId())) {
            logTicketHistory(ticket, updater, "status", ticket.getStatus().getName(), newStatus.getName());
            ticket.setStatus(newStatus);
        }
        
        Ticket updatedTicket = ticketRepository.save(ticket);
        return new TicketResponseDTO(updatedTicket);
    }

    @Transactional
    public TicketResponseDTO assignTicket(Long id, Long technicianId, Long updaterId) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + id));
        
        User updater = userRepository.findById(updaterId)
                .orElseThrow(() -> new ResourceNotFoundException("Updater user not found with ID: " + updaterId));
        
        User newTechnician = userRepository.findById(technicianId)
                .orElseThrow(() -> new ResourceNotFoundException("Technician not found with ID: " + technicianId));
        
        if (ticket.getTechnician() == null || !newTechnician.getUserID().equals(ticket.getTechnician().getUserID())) {
            String oldTechnician = (ticket.getTechnician() != null) ? ticket.getTechnician().getUsername() : "null";
            logTicketHistory(ticket, updater, "technician", oldTechnician, newTechnician.getUsername());
            ticket.setTechnician(newTechnician);
        }
        
        Ticket updatedTicket = ticketRepository.save(ticket);
        return new TicketResponseDTO(updatedTicket);
    }

    // Helper method to log ticket history
    private void logTicketHistory(Ticket ticket, User changedBy, String fieldName, String oldValue, String newValue) {
        TicketHistory history = new TicketHistory();
        history.setTicket(ticket);
        history.setChangeDate(LocalDateTime.now());
        history.setChangedBy(changedBy);
        history.setFieldName(fieldName);
        history.setOldValue(oldValue);
        history.setNewValue(newValue);
        ticketHistoryRepository.save(history);
    }
}
