package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.Priority;
import com.example.SupportSageTicketingSystem.model.Status;
import com.example.SupportSageTicketingSystem.model.Ticket;
import com.example.SupportSageTicketingSystem.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    long countByTechnician(User technician);
    
    Page<Ticket> findByRequesterUserID(Long requesterId, Pageable pageable);
    
    Page<Ticket> findByTechnicianUserID(Long technicianId, Pageable pageable);
    
    Page<Ticket> findByStatus(Status status, Pageable pageable);
    
    Page<Ticket> findByPriority(Priority priority, Pageable pageable);
    
    // Dashboard metrics methods
    long countByCreationDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    long countByStatusAndCreationDateBetween(Status status, LocalDateTime startDate, LocalDateTime endDate);
    
    long countByPriorityAndCreationDateBetween(Priority priority, LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.dueDate < :now AND t.status NOT IN (com.example.SupportSageTicketingSystem.model.Status.RESOLVED, com.example.SupportSageTicketingSystem.model.Status.CLOSED)")
    long countBySlaBreached(@Param("now") LocalDateTime now);
    
    List<Ticket> findByCreationDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    long countByTechnicianUserIDAndCreationDateBetween(Long technicianId, LocalDateTime startDate, LocalDateTime endDate);
    
    long countByTechnicianUserIDAndStatusAndCreationDateBetween(Long technicianId, Status status, LocalDateTime startDate, LocalDateTime endDate);
    
    List<Ticket> findByTechnicianUserIDAndStatusInAndCreationDateBetween(Long technicianId, List<Status> statuses, LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT t FROM Ticket t ORDER BY t.lastUpdated DESC")
    List<Ticket> findTopByOrderByLastUpdatedDesc(Pageable pageable);
    
    @Query("SELECT t FROM Ticket t WHERE t.dueDate < :now")
    List<Ticket> findOverdueTickets(@Param("now") LocalDateTime now);
    
    @Query("SELECT t.technician.userID, CONCAT(t.technician.firstName, ' ', t.technician.lastName), " +
           "COUNT(t), " +
           "SUM(CASE WHEN t.status = com.example.SupportSageTicketingSystem.model.Status.OPEN THEN 1 ELSE 0 END), " +
           "SUM(CASE WHEN t.status = com.example.SupportSageTicketingSystem.model.Status.IN_PROGRESS THEN 1 ELSE 0 END), " +
           "SUM(CASE WHEN t.status = com.example.SupportSageTicketingSystem.model.Status.RESOLVED THEN 1 ELSE 0 END) " +
           "FROM Ticket t " +
           "WHERE t.technician IS NOT NULL " +
           "AND (:departmentId IS NULL OR t.department.departmentID = :departmentId) " +
           "GROUP BY t.technician.userID, t.technician.firstName, t.technician.lastName")
    List<Object[]> getTechnicianWorkload(@Param("departmentId") Long departmentId);
    
    @Query("SELECT t.category.categoryID, t.category.categoryName, COUNT(t) " +
           "FROM Ticket t " +
           "WHERE t.creationDate BETWEEN :startDate AND :endDate " +
           "GROUP BY t.category.categoryID, t.category.categoryName " +
           "ORDER BY COUNT(t) DESC")
    List<Object[]> getCategoryCounts(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT t.department.departmentID, t.department.departmentName, " +
           "COUNT(t), " +
           "SUM(CASE WHEN t.status IN (com.example.SupportSageTicketingSystem.model.Status.RESOLVED, com.example.SupportSageTicketingSystem.model.Status.CLOSED) THEN 1 ELSE 0 END), " +
           "AVG(CASE WHEN t.status IN (com.example.SupportSageTicketingSystem.model.Status.RESOLVED, com.example.SupportSageTicketingSystem.model.Status.CLOSED) THEN " +
           "TIMESTAMPDIFF(HOUR, t.creationDate, t.lastUpdated) ELSE NULL END) " +
           "FROM Ticket t " +
           "WHERE t.creationDate BETWEEN :startDate AND :endDate " +
           "GROUP BY t.department.departmentID, t.department.departmentName")
    List<Object[]> getDepartmentPerformance(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT t FROM Ticket t WHERE " +
           "(:query IS NULL OR LOWER(t.subject) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(t.description) LIKE LOWER(CONCAT('%', :query, '%'))) AND " +
           "(:status IS NULL OR t.status = :status) AND " +
           "(:priority IS NULL OR t.priority = :priority) AND " +
           "(:categoryId IS NULL OR t.category.categoryID = :categoryId) AND " +
           "(:departmentId IS NULL OR t.department.departmentID = :departmentId)")
    Page<Ticket> searchTickets(@Param("query") String query,
                               @Param("status") Status status,
                               @Param("priority") Priority priority,
                               @Param("categoryId") Long categoryId,
                               @Param("departmentId") Long departmentId,
                               Pageable pageable);
}
