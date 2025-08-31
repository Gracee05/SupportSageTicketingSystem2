package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.TicketHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketHistoryRepository extends JpaRepository<TicketHistory, Long> {
    
    // Find all history records for a specific ticket
    List<TicketHistory> findByTicketTicketID(Long ticketId);
    
    // Find all history records by a specific user
    List<TicketHistory> findByChangedByUserID(Long userId);
}
