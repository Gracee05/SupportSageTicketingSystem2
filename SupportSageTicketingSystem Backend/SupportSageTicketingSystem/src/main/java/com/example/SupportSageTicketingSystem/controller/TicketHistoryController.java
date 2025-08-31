package com.example.SupportSageTicketingSystem.controller;

import com.example.SupportSageTicketingSystem.dto.TicketHistoryDTO;
import com.example.SupportSageTicketingSystem.service.TicketHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-history")
@CrossOrigin(origins = "*")
public class TicketHistoryController {

    @Autowired
    private TicketHistoryService ticketHistoryService;

    // Get Ticket History by ID
    @GetMapping("/{id}")
    public ResponseEntity<TicketHistoryDTO> getTicketHistoryById(@PathVariable Long id) {
        try {
            TicketHistoryDTO history = ticketHistoryService.getTicketHistoryById(id);
            return new ResponseEntity<>(history, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Get All Ticket History for a specific ticket
    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<List<TicketHistoryDTO>> getTicketHistoryByTicketId(@PathVariable Long ticketId) {
        try {
            List<TicketHistoryDTO> historyList = ticketHistoryService.getTicketHistoryByTicketId(ticketId);
            return new ResponseEntity<>(historyList, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get All Ticket History
    @GetMapping
    public ResponseEntity<List<TicketHistoryDTO>> getAllTicketHistory() {
        try {
            List<TicketHistoryDTO> historyList = ticketHistoryService.getAllTicketHistory();
            return new ResponseEntity<>(historyList, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Delete Ticket History by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicketHistory(@PathVariable Long id) {
        try {
            ticketHistoryService.deleteTicketHistory(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
