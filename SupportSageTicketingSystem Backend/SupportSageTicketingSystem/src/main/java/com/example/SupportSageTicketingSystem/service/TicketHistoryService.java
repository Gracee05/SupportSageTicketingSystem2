package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.TicketHistoryDTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.TicketHistory;
import com.example.SupportSageTicketingSystem.repository.TicketHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketHistoryService {

    @Autowired
    private TicketHistoryRepository ticketHistoryRepository;

    // Get Ticket History by ID
    public TicketHistoryDTO getTicketHistoryById(Long id) {
        TicketHistory history = ticketHistoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket history not found with ID: " + id));
        return convertToDTO(history);
    }

    // Get All Ticket History for a specific ticket
    public List<TicketHistoryDTO> getTicketHistoryByTicketId(Long ticketId) {
        List<TicketHistory> historyList = ticketHistoryRepository.findByTicketTicketID(ticketId);
        return historyList.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get All Ticket History
    public List<TicketHistoryDTO> getAllTicketHistory() {
        List<TicketHistory> historyList = ticketHistoryRepository.findAll();
        return historyList.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Delete Ticket History by ID
    public void deleteTicketHistory(Long id) {
        if (!ticketHistoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Ticket history not found with ID: " + id);
        }
        ticketHistoryRepository.deleteById(id);
    }

    // Helper method to convert Entity to DTO
    private TicketHistoryDTO convertToDTO(TicketHistory history) {
        return new TicketHistoryDTO(history);
    }
}
