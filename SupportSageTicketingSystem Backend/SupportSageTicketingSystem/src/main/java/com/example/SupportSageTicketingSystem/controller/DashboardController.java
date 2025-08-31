package com.example.SupportSageTicketingSystem.controller;

import com.example.SupportSageTicketingSystem.service.DashboardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/metrics")
    public ResponseEntity<Map<String, Object>> getDashboardMetrics(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) Long technicianId) {
        
        Map<String, Object> metrics = dashboardService.getDashboardMetrics(startDate, endDate, departmentId, technicianId);
        return new ResponseEntity<>(metrics, HttpStatus.OK);
    }

    @GetMapping("/tickets-by-status")
    public ResponseEntity<Map<String, Object>> getTicketsByStatus(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {
        
        Map<String, Object> statusData = dashboardService.getTicketsByStatus(startDate, endDate);
        return new ResponseEntity<>(statusData, HttpStatus.OK);
    }

    @GetMapping("/tickets-by-priority")
    public ResponseEntity<Map<String, Object>> getTicketsByPriority(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {
        
        Map<String, Object> priorityData = dashboardService.getTicketsByPriority(startDate, endDate);
        return new ResponseEntity<>(priorityData, HttpStatus.OK);
    }

    @GetMapping("/sla-performance")
    public ResponseEntity<Map<String, Object>> getSlaPerformance(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @RequestParam(required = false) Long departmentId) {
        
        Map<String, Object> slaData = dashboardService.getSlaPerformance(startDate, endDate, departmentId);
        return new ResponseEntity<>(slaData, HttpStatus.OK);
    }

    @GetMapping("/technician-workload")
    public ResponseEntity<Map<String, Object>> getTechnicianWorkload(
            @RequestParam(required = false) Long departmentId) {
        
        Map<String, Object> workloadData = dashboardService.getTechnicianWorkload(departmentId);
        return new ResponseEntity<>(workloadData, HttpStatus.OK);
    }

    @GetMapping("/trending-categories")
    public ResponseEntity<Map<String, Object>> getTrendingCategories(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {
        
        Map<String, Object> categoryData = dashboardService.getTrendingCategories(startDate, endDate);
        return new ResponseEntity<>(categoryData, HttpStatus.OK);
    }

    @GetMapping("/personal-metrics/{userId}")
    public ResponseEntity<Map<String, Object>> getPersonalMetrics(
            @PathVariable Long userId,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {
        
        Map<String, Object> personalData = dashboardService.getPersonalMetrics(userId, startDate, endDate);
        return new ResponseEntity<>(personalData, HttpStatus.OK);
    }

    @GetMapping("/department-performance")
    public ResponseEntity<Map<String, Object>> getDepartmentPerformance(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {
        
        Map<String, Object> deptData = dashboardService.getDepartmentPerformance(startDate, endDate);
        return new ResponseEntity<>(deptData, HttpStatus.OK);
    }

    @GetMapping("/overdue-tickets")
    public ResponseEntity<Map<String, Object>> getOverdueTickets(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) Long technicianId) {
        
        Map<String, Object> overdueData = dashboardService.getOverdueTickets(departmentId, technicianId);
        return new ResponseEntity<>(overdueData, HttpStatus.OK);
    }

    @GetMapping("/recent-activity")
    public ResponseEntity<Map<String, Object>> getRecentActivity(
            @RequestParam(defaultValue = "10") int limit) {
        
        Map<String, Object> activityData = dashboardService.getRecentActivity(limit);
        return new ResponseEntity<>(activityData, HttpStatus.OK);
    }
}
