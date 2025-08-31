package com.example.SupportSageTicketingSystem.service;

import java.time.LocalDate;
import java.util.Map;

public interface DashboardService {
    
    /**
     * Get comprehensive dashboard metrics
     */
    Map<String, Object> getDashboardMetrics(LocalDate startDate, LocalDate endDate, Long departmentId, Long technicianId);
    
    /**
     * Get ticket distribution by status
     */
    Map<String, Object> getTicketsByStatus(LocalDate startDate, LocalDate endDate);
    
    /**
     * Get ticket distribution by priority
     */
    Map<String, Object> getTicketsByPriority(LocalDate startDate, LocalDate endDate);
    
    /**
     * Get SLA performance metrics
     */
    Map<String, Object> getSlaPerformance(LocalDate startDate, LocalDate endDate, Long departmentId);
    
    /**
     * Get technician workload distribution
     */
    Map<String, Object> getTechnicianWorkload(Long departmentId);
    
    /**
     * Get trending ticket categories
     */
    Map<String, Object> getTrendingCategories(LocalDate startDate, LocalDate endDate);
    
    /**
     * Get personal metrics for a specific user
     */
    Map<String, Object> getPersonalMetrics(Long userId, LocalDate startDate, LocalDate endDate);
    
    /**
     * Get department performance metrics
     */
    Map<String, Object> getDepartmentPerformance(LocalDate startDate, LocalDate endDate);
    
    /**
     * Get overdue tickets information
     */
    Map<String, Object> getOverdueTickets(Long departmentId, Long technicianId);
    
    /**
     * Get recent system activity
     */
    Map<String, Object> getRecentActivity(int limit);
}
