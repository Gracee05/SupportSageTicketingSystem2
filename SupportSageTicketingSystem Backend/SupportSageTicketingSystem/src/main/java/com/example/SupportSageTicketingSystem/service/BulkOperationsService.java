package com.example.SupportSageTicketingSystem.service;

import java.util.List;
import java.util.Map;

public interface BulkOperationsService {
    
    /**
     * Bulk update status for multiple tickets
     */
    Map<String, Object> bulkUpdateStatus(List<Long> ticketIds, String newStatus, Long updaterId);
    
    /**
     * Bulk update priority for multiple tickets
     */
    Map<String, Object> bulkUpdatePriority(List<Long> ticketIds, String newPriority, Long updaterId);
    
    /**
     * Bulk assign multiple tickets to a technician
     */
    Map<String, Object> bulkAssign(List<Long> ticketIds, Long technicianId, Long updaterId);
    
    /**
     * Bulk update department for multiple tickets
     */
    Map<String, Object> bulkUpdateDepartment(List<Long> ticketIds, Long departmentId, Long updaterId);
    
    /**
     * Bulk delete multiple tickets
     */
    Map<String, Object> bulkDelete(List<Long> ticketIds, Long deleterId);
    
    /**
     * Export multiple tickets in specified format
     */
    Map<String, Object> exportTickets(List<Long> ticketIds, String format);
    
    /**
     * Validate bulk operation before execution
     */
    Map<String, Object> validateBulkOperation(List<Long> ticketIds, String operation, String newValue);
}
