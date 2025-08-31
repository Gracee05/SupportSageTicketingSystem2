package com.example.SupportSageTicketingSystem.controller;

import com.example.SupportSageTicketingSystem.dto.TicketCreationDTO;
import com.example.SupportSageTicketingSystem.dto.TicketResponseDTO;
import com.example.SupportSageTicketingSystem.dto.TicketUpdateDTO;
import com.example.SupportSageTicketingSystem.service.TicketService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "*")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ResponseEntity<TicketResponseDTO> createTicket(@RequestBody TicketCreationDTO ticketCreationDTO) {
        TicketResponseDTO createdTicket = ticketService.createTicket(ticketCreationDTO);
        return new ResponseEntity<>(createdTicket, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id)
                .map(ticketResponseDTO -> new ResponseEntity<>(ticketResponseDTO, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<Page<TicketResponseDTO>> getAllTickets(Pageable pageable) {
        Page<TicketResponseDTO> tickets = ticketService.getAllTickets(pageable);
        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }

    @GetMapping("/requester/{requesterId}")
    public ResponseEntity<Page<TicketResponseDTO>> getTicketsByRequester(@PathVariable Long requesterId, Pageable pageable) {
        Page<TicketResponseDTO> tickets = ticketService.getTicketsByRequester(requesterId, pageable);
        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }

    @GetMapping("/technician/{technicianId}")
    public ResponseEntity<Page<TicketResponseDTO>> getTicketsByTechnician(@PathVariable Long technicianId, Pageable pageable) {
        Page<TicketResponseDTO> tickets = ticketService.getTicketsByTechnician(technicianId, pageable);
        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<TicketResponseDTO>> getTicketsByStatus(@PathVariable String status, Pageable pageable) {
        Page<TicketResponseDTO> tickets = ticketService.getTicketsByStatus(status, pageable);
        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<Page<TicketResponseDTO>> getTicketsByPriority(@PathVariable String priority, Pageable pageable) {
        Page<TicketResponseDTO> tickets = ticketService.getTicketsByPriority(priority, pageable);
        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TicketResponseDTO>> searchTickets(
            @RequestParam String query,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long departmentId,
            Pageable pageable) {
        Page<TicketResponseDTO> tickets = ticketService.searchTickets(query, status, priority, categoryId, departmentId, pageable);
        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> updateTicket(@PathVariable Long id, @RequestBody TicketUpdateDTO ticketUpdateDTO,
                                                          @RequestParam Long updaterId) {
        TicketResponseDTO updatedTicket = ticketService.updateTicket(id, ticketUpdateDTO, updaterId);
        return new ResponseEntity<>(updatedTicket, HttpStatus.OK);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<TicketResponseDTO> updateTicketStatus(
            @PathVariable Long id, 
            @RequestParam String status,
            @RequestParam Long updaterId) {
        TicketResponseDTO updatedTicket = ticketService.updateTicketStatus(id, status, updaterId);
        return new ResponseEntity<>(updatedTicket, HttpStatus.OK);
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<TicketResponseDTO> assignTicket(
            @PathVariable Long id, 
            @RequestParam Long technicianId,
            @RequestParam Long updaterId) {
        TicketResponseDTO updatedTicket = ticketService.assignTicket(id, technicianId, updaterId);
        return new ResponseEntity<>(updatedTicket, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/filter-options")
    public ResponseEntity<Map<String, Object>> getFilterOptions() {
        Map<String, Object> filterOptions = ticketService.getFilterOptions();
        return new ResponseEntity<>(filterOptions, HttpStatus.OK);
    }
}
