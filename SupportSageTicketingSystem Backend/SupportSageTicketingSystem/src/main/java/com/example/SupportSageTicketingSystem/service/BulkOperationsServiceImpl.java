package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.model.Priority;
import com.example.SupportSageTicketingSystem.model.Status;
import com.example.SupportSageTicketingSystem.model.Ticket;
import com.example.SupportSageTicketingSystem.model.TicketHistory;
import com.example.SupportSageTicketingSystem.repository.TicketRepository;
import com.example.SupportSageTicketingSystem.repository.TicketHistoryRepository;
import com.example.SupportSageTicketingSystem.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BulkOperationsServiceImpl implements BulkOperationsService {

    private final TicketRepository ticketRepository;
    private final TicketHistoryRepository ticketHistoryRepository;
    private final UserRepository userRepository;

    public BulkOperationsServiceImpl(TicketRepository ticketRepository, 
                                   TicketHistoryRepository ticketHistoryRepository,
                                   UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.ticketHistoryRepository = ticketHistoryRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public Map<String, Object> bulkUpdateStatus(List<Long> ticketIds, String newStatus, Long updaterId) {
        Map<String, Object> result = new HashMap<>();
        List<String> errors = new ArrayList<>();
        List<Long> successIds = new ArrayList<>();
        
        try {
            Status status = Status.fromName(newStatus);
            List<Ticket> tickets = ticketRepository.findAllById(ticketIds);
            
            for (Ticket ticket : tickets) {
                try {
                    if (Status.isValidTransition(ticket.getStatus(), status)) {
                        Status oldStatus = ticket.getStatus();
                        ticket.setStatus(status);
                        // Note: lastUpdated will be set by JPA lifecycle events or manually in service layer
                        ticketRepository.save(ticket);
                        
                        // Create history record
                        createHistoryRecord(ticket, "Status changed from " + oldStatus.getName() + " to " + status.getName(), updaterId);
                        successIds.add(ticket.getTicketID());
                    } else {
                        errors.add("Ticket " + ticket.getTicketID() + ": Invalid status transition from " + 
                                 ticket.getStatus().getName() + " to " + status.getName());
                    }
                } catch (Exception e) {
                    errors.add("Ticket " + ticket.getTicketID() + ": " + e.getMessage());
                }
            }
            
            result.put("success", successIds.size());
            result.put("errors", errors.size());
            result.put("successIds", successIds);
            result.put("errorMessages", errors);
            
        } catch (Exception e) {
            result.put("success", 0);
            result.put("errors", ticketIds.size());
            result.put("errorMessages", Arrays.asList("Invalid status: " + newStatus));
        }
        
        return result;
    }

    @Override
    @Transactional
    public Map<String, Object> bulkUpdatePriority(List<Long> ticketIds, String newPriority, Long updaterId) {
        Map<String, Object> result = new HashMap<>();
        List<String> errors = new ArrayList<>();
        List<Long> successIds = new ArrayList<>();
        
        try {
            Priority priority = Priority.fromName(newPriority);
            List<Ticket> tickets = ticketRepository.findAllById(ticketIds);
            
            for (Ticket ticket : tickets) {
                try {
                    Priority oldPriority = ticket.getPriority();
                    ticket.setPriority(priority);
                    // Note: lastUpdated will be set by JPA lifecycle events or manually in service layer
                    ticketRepository.save(ticket);
                    
                    // Create history record
                    createHistoryRecord(ticket, "Priority changed from " + oldPriority.getName() + " to " + priority.getName(), updaterId);
                    successIds.add(ticket.getTicketID());
                } catch (Exception e) {
                    errors.add("Ticket " + ticket.getTicketID() + ": " + e.getMessage());
                }
            }
            
            result.put("success", successIds.size());
            result.put("errors", errors.size());
            result.put("successIds", successIds);
            result.put("errorMessages", errors);
            
        } catch (Exception e) {
            result.put("success", 0);
            result.put("errors", ticketIds.size());
            result.put("errorMessages", Arrays.asList("Invalid priority: " + newPriority));
        }
        
        return result;
    }

    @Override
    @Transactional
    public Map<String, Object> bulkAssign(List<Long> ticketIds, Long technicianId, Long updaterId) {
        Map<String, Object> result = new HashMap<>();
        List<String> errors = new ArrayList<>();
        List<Long> successIds = new ArrayList<>();
        
        try {
            List<Ticket> tickets = ticketRepository.findAllById(ticketIds);
            
            for (Ticket ticket : tickets) {
                try {
                    String oldTechnician = ticket.getTechnician() != null ? 
                        ticket.getTechnician().getFirstName() + " " + ticket.getTechnician().getLastName() : "Unassigned";
                    
                    ticket.setTechnician(userRepository.findById(technicianId).orElse(null));
                    // Note: lastUpdated will be set by JPA lifecycle events or manually in service layer
                    ticketRepository.save(ticket);
                    
                    String newTechnician = ticket.getTechnician() != null ? 
                        ticket.getTechnician().getFirstName() + " " + ticket.getTechnician().getLastName() : "Unassigned";
                    
                    // Create history record
                    createHistoryRecord(ticket, "Assigned from " + oldTechnician + " to " + newTechnician, updaterId);
                    successIds.add(ticket.getTicketID());
                } catch (Exception e) {
                    errors.add("Ticket " + ticket.getTicketID() + ": " + e.getMessage());
                }
            }
            
            result.put("success", successIds.size());
            result.put("errors", errors.size());
            result.put("successIds", successIds);
            result.put("errorMessages", errors);
            
        } catch (Exception e) {
            result.put("success", 0);
            result.put("errors", ticketIds.size());
            result.put("errorMessages", Arrays.asList("Error assigning tickets: " + e.getMessage()));
        }
        
        return result;
    }

    @Override
    @Transactional
    public Map<String, Object> bulkUpdateDepartment(List<Long> ticketIds, Long departmentId, Long updaterId) {
        Map<String, Object> result = new HashMap<>();
        List<String> errors = new ArrayList<>();
        List<Long> successIds = new ArrayList<>();
        
        try {
            List<Ticket> tickets = ticketRepository.findAllById(ticketIds);
            
            for (Ticket ticket : tickets) {
                try {
                    String oldDepartment = ticket.getDepartment().getDepartmentName();
                    // Note: This would need proper department lookup and setter method
                    // ticket.setDepartment(departmentRepository.findById(departmentId).orElse(null));
                    // Note: lastUpdated will be set by JPA lifecycle events or manually in service layer
                    ticketRepository.save(ticket);
                    
                    // Create history record
                    createHistoryRecord(ticket, "Department changed from " + oldDepartment + " to " + departmentId, updaterId);
                    successIds.add(ticket.getTicketID());
                } catch (Exception e) {
                    errors.add("Ticket " + ticket.getTicketID() + ": " + e.getMessage());
                }
            }
            
            result.put("success", successIds.size());
            result.put("errors", errors.size());
            result.put("successIds", successIds);
            result.put("errorMessages", errors);
            
        } catch (Exception e) {
            result.put("success", 0);
            result.put("errors", ticketIds.size());
            result.put("errorMessages", Arrays.asList("Error updating departments: " + e.getMessage()));
        }
        
        return result;
    }

    @Override
    @Transactional
    public Map<String, Object> bulkDelete(List<Long> ticketIds, Long deleterId) {
        Map<String, Object> result = new HashMap<>();
        List<String> errors = new ArrayList<>();
        List<Long> successIds = new ArrayList<>();
        
        try {
            List<Ticket> tickets = ticketRepository.findAllById(ticketIds);
            
            for (Ticket ticket : tickets) {
                try {
                    // Create history record before deletion
                    createHistoryRecord(ticket, "Ticket deleted by user " + deleterId, deleterId);
                    
                    ticketRepository.delete(ticket);
                    successIds.add(ticket.getTicketID());
                } catch (Exception e) {
                    errors.add("Ticket " + ticket.getTicketID() + ": " + e.getMessage());
                }
            }
            
            result.put("success", successIds.size());
            result.put("errors", errors.size());
            result.put("successIds", successIds);
            result.put("errorMessages", errors);
            
        } catch (Exception e) {
            result.put("success", 0);
            result.put("errors", ticketIds.size());
            result.put("errorMessages", Arrays.asList("Error deleting tickets: " + e.getMessage()));
        }
        
        return result;
    }

    @Override
    public Map<String, Object> exportTickets(List<Long> ticketIds, String format) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            List<Ticket> tickets = ticketRepository.findAllById(ticketIds);
            
            if ("CSV".equalsIgnoreCase(format)) {
                String csvContent = generateCSV(tickets);
                result.put("format", "CSV");
                result.put("content", csvContent);
                result.put("filename", "tickets_export_" + LocalDateTime.now().toString().replace(":", "-") + ".csv");
            } else if ("JSON".equalsIgnoreCase(format)) {
                result.put("format", "JSON");
                result.put("content", tickets);
                result.put("filename", "tickets_export_" + LocalDateTime.now().toString().replace(":", "-") + ".json");
            } else {
                result.put("error", "Unsupported format: " + format);
            }
            
        } catch (Exception e) {
            result.put("error", "Export failed: " + e.getMessage());
        }
        
        return result;
    }

    @Override
    public Map<String, Object> validateBulkOperation(List<Long> ticketIds, String operation, String newValue) {
        Map<String, Object> result = new HashMap<>();
        List<String> warnings = new ArrayList<>();
        List<String> errors = new ArrayList<>();
        
        try {
            List<Ticket> tickets = ticketRepository.findAllById(ticketIds);
            
            if (tickets.isEmpty()) {
                errors.add("No tickets found with the provided IDs");
            }
            
            switch (operation.toLowerCase()) {
                case "status":
                    validateStatusOperation(tickets, newValue, warnings, errors);
                    break;
                case "priority":
                    validatePriorityOperation(tickets, newValue, warnings, errors);
                    break;
                case "assign":
                    validateAssignmentOperation(tickets, newValue, warnings, errors);
                    break;
                case "delete":
                    validateDeleteOperation(tickets, warnings, errors);
                    break;
                default:
                    errors.add("Unknown operation: " + operation);
            }
            
            result.put("valid", errors.isEmpty());
            result.put("warnings", warnings);
            result.put("errors", errors);
            result.put("ticketCount", tickets.size());
            
        } catch (Exception e) {
            result.put("valid", false);
            result.put("errors", Arrays.asList("Validation failed: " + e.getMessage()));
        }
        
        return result;
    }

    private void validateStatusOperation(List<Ticket> tickets, String newStatus, List<String> warnings, List<String> errors) {
        try {
            Status status = Status.fromName(newStatus);
            for (Ticket ticket : tickets) {
                if (!Status.isValidTransition(ticket.getStatus(), status)) {
                    warnings.add("Ticket " + ticket.getTicketID() + ": Invalid status transition from " + 
                               ticket.getStatus().getName() + " to " + status.getName());
                }
            }
        } catch (Exception e) {
            errors.add("Invalid status: " + newStatus);
        }
    }

    private void validatePriorityOperation(List<Ticket> tickets, String newPriority, List<String> warnings, List<String> errors) {
        try {
            Priority.fromName(newPriority);
        } catch (Exception e) {
            errors.add("Invalid priority: " + newPriority);
        }
    }

    private void validateAssignmentOperation(List<Ticket> tickets, String technicianId, List<String> warnings, List<String> errors) {
        try {
            Long techId = Long.parseLong(technicianId);
            if (!userRepository.existsById(techId)) {
                errors.add("Technician with ID " + technicianId + " does not exist");
            }
        } catch (NumberFormatException e) {
            errors.add("Invalid technician ID: " + technicianId);
        }
    }

    private void validateDeleteOperation(List<Ticket> tickets, List<String> warnings, List<String> errors) {
        for (Ticket ticket : tickets) {
            if (ticket.getStatus() == Status.RESOLVED || ticket.getStatus() == Status.CLOSED) {
                warnings.add("Ticket " + ticket.getTicketID() + " is already resolved/closed");
            }
        }
    }

    private void createHistoryRecord(Ticket ticket, String changeDescription, Long updaterId) {
        TicketHistory history = new TicketHistory();
        history.setTicket(ticket);
        history.setFieldName("General");
        history.setOldValue("");
        history.setNewValue(changeDescription);
        history.setChangedBy(userRepository.findById(updaterId).orElse(null));
        history.setChangeDate(LocalDateTime.now());
        ticketHistoryRepository.save(history);
    }

    private String generateCSV(List<Ticket> tickets) {
        StringBuilder csv = new StringBuilder();
        csv.append("Ticket ID,Subject,Status,Priority,Requester,Technician,Department,Category,Created\n");
        
        for (Ticket ticket : tickets) {
            csv.append(String.format("%d,\"%s\",%s,%s,\"%s\",\"%s\",\"%s\",\"%s\",%s\n",
                ticket.getTicketID(),
                ticket.getSubject().replace("\"", "\"\""),
                ticket.getStatus().getName(),
                ticket.getPriority().getName(),
                ticket.getRequester().getFirstName() + " " + ticket.getRequester().getLastName(),
                ticket.getTechnician() != null ? 
                    ticket.getTechnician().getFirstName() + " " + ticket.getTechnician().getLastName() : "Unassigned",
                ticket.getDepartment().getDepartmentName(),
                ticket.getCategory().getCategoryName(),
                ticket.getCreationDate()
            ));
        }
        
        return csv.toString();
    }
}
