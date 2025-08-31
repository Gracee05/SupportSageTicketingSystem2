package com.example.SupportSageTicketingSystem.controller;

import com.example.SupportSageTicketingSystem.service.BulkOperationsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bulk")
@CrossOrigin(origins = "*")
public class BulkOperationsController {

    private final BulkOperationsService bulkOperationsService;

    public BulkOperationsController(BulkOperationsService bulkOperationsService) {
        this.bulkOperationsService = bulkOperationsService;
    }

    @PutMapping("/status")
    public ResponseEntity<Map<String, Object>> bulkUpdateStatus(
            @RequestParam List<Long> ticketIds,
            @RequestParam String newStatus,
            @RequestParam Long updaterId) {
        
        Map<String, Object> result = bulkOperationsService.bulkUpdateStatus(ticketIds, newStatus, updaterId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/priority")
    public ResponseEntity<Map<String, Object>> bulkUpdatePriority(
            @RequestParam List<Long> ticketIds,
            @RequestParam String newPriority,
            @RequestParam Long updaterId) {
        
        Map<String, Object> result = bulkOperationsService.bulkUpdatePriority(ticketIds, newPriority, updaterId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/assign")
    public ResponseEntity<Map<String, Object>> bulkAssign(
            @RequestParam List<Long> ticketIds,
            @RequestParam Long technicianId,
            @RequestParam Long updaterId) {
        
        Map<String, Object> result = bulkOperationsService.bulkAssign(ticketIds, technicianId, updaterId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/department")
    public ResponseEntity<Map<String, Object>> bulkUpdateDepartment(
            @RequestParam List<Long> ticketIds,
            @RequestParam Long departmentId,
            @RequestParam Long updaterId) {
        
        Map<String, Object> result = bulkOperationsService.bulkUpdateDepartment(ticketIds, departmentId, updaterId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/tickets")
    public ResponseEntity<Map<String, Object>> bulkDelete(
            @RequestParam List<Long> ticketIds,
            @RequestParam Long deleterId) {
        
        Map<String, Object> result = bulkOperationsService.bulkDelete(ticketIds, deleterId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("/export")
    public ResponseEntity<Map<String, Object>> exportTickets(
            @RequestParam List<Long> ticketIds,
            @RequestParam String format) {
        
        Map<String, Object> result = bulkOperationsService.exportTickets(ticketIds, format);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/validation")
    public ResponseEntity<Map<String, Object>> validateBulkOperation(
            @RequestParam List<Long> ticketIds,
            @RequestParam String operation,
            @RequestParam(required = false) String newValue) {
        
        Map<String, Object> result = bulkOperationsService.validateBulkOperation(ticketIds, operation, newValue);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
