package com.example.SupportSageTicketingSystem.dto;

import com.example.SupportSageTicketingSystem.model.Priority;
import com.example.SupportSageTicketingSystem.model.Status;
import com.example.SupportSageTicketingSystem.model.Ticket;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TicketResponseDTO {
    private Long ticketID;
    private String subject;
    private String description;
    private LocalDateTime creationDate;
    private LocalDateTime dueDate;
    private LocalDateTime lastUpdated;
    
    // User information
    private Long requesterId;
    private String requesterName;
    private String requesterEmail;
    
    private Long technicianId;
    private String technicianName;
    private String technicianEmail;
    
    // Category and Department
    private Long categoryId;
    private String categoryName;
    private Long departmentId;
    private String departmentName;
    
    // Priority and Status
    private Long priorityId;
    private String priorityName;
    private Long statusId;
    private String statusName;
    
    // SLA
    private Long slaId;
    private String slaName;
    private Integer slaHours;
    
    // Additional fields
    private List<CommentDTO> comments;
    private List<AttachmentDTO> attachments;
    private List<TicketHistoryDTO> ticketHistory;
    
    // SLA tracking
    private boolean slaBreached;
    private LocalDateTime slaDeadline;
    private Integer hoursUntilBreach;

    // Default constructor
    public TicketResponseDTO() {}

    // Constructor with all fields
    public TicketResponseDTO(Long ticketID, String subject, String description, 
                           LocalDateTime creationDate, LocalDateTime dueDate, LocalDateTime lastUpdated,
                           Long requesterId, String requesterName, String requesterEmail,
                           Long technicianId, String technicianName, String technicianEmail,
                           Long categoryId, String categoryName, Long departmentId, String departmentName,
                           Long priorityId, String priorityName, Long statusId, String statusName,
                           Long slaId, String slaName, Integer slaHours) {
        this.ticketID = ticketID;
        this.subject = subject;
        this.description = description;
        this.creationDate = creationDate;
        this.dueDate = dueDate;
        this.lastUpdated = lastUpdated;
        this.requesterId = requesterId;
        this.requesterName = requesterName;
        this.requesterEmail = requesterEmail;
        this.technicianId = technicianId;
        this.technicianName = technicianName;
        this.technicianEmail = technicianEmail;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.priorityId = priorityId;
        this.priorityName = priorityName;
        this.statusId = statusId;
        this.statusName = statusName;
        this.slaId = slaId;
        this.slaName = slaName;
        this.slaHours = slaHours;
    }

    // Constructor from Priority and Status enums
    public TicketResponseDTO(Long ticketID, String subject, String description, 
                           LocalDateTime creationDate, LocalDateTime dueDate, LocalDateTime lastUpdated,
                           Long requesterId, String requesterName, String requesterEmail,
                           Long technicianId, String technicianName, String technicianEmail,
                           Long categoryId, String categoryName, Long departmentId, String departmentName,
                           Priority priority, Status status, Long slaId, String slaName, Integer slaHours) {
        this.ticketID = ticketID;
        this.subject = subject;
        this.description = description;
        this.creationDate = creationDate;
        this.dueDate = dueDate;
        this.lastUpdated = lastUpdated;
        this.requesterId = requesterId;
        this.requesterName = requesterName;
        this.requesterEmail = requesterEmail;
        this.technicianId = technicianId;
        this.technicianName = technicianName;
        this.technicianEmail = technicianEmail;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.priorityId = priority.getId();
        this.priorityName = priority.getName();
        this.statusId = status.getId();
        this.statusName = status.getName();
        this.slaId = slaId;
        this.slaName = slaName;
        this.slaHours = slaHours;
    }

    // Constructor from Ticket entity
    public TicketResponseDTO(Ticket ticket) {
        this.ticketID = ticket.getTicketID();
        this.subject = ticket.getSubject();
        this.description = ticket.getDescription();
        this.creationDate = ticket.getCreationDate();
        this.dueDate = ticket.getDueDate();
        this.lastUpdated = ticket.getLastUpdated();
        this.requesterId = ticket.getRequester() != null ? ticket.getRequester().getUserID() : null;
        this.requesterName = ticket.getRequester() != null ? 
            ticket.getRequester().getFirstName() + " " + ticket.getRequester().getLastName() : "Unknown";
        this.requesterEmail = ticket.getRequester() != null ? ticket.getRequester().getEmail() : "";
        this.technicianId = ticket.getTechnician() != null ? ticket.getTechnician().getUserID() : null;
        this.technicianName = ticket.getTechnician() != null ? 
            ticket.getTechnician().getFirstName() + " " + ticket.getTechnician().getLastName() : "Unassigned";
        this.technicianEmail = ticket.getTechnician() != null ? ticket.getTechnician().getEmail() : "";
        this.categoryId = ticket.getCategory() != null ? ticket.getCategory().getCategoryID() : null;
        this.categoryName = ticket.getCategory() != null ? ticket.getCategory().getCategoryName() : "";
        this.departmentId = ticket.getDepartment() != null ? ticket.getDepartment().getDepartmentID() : null;
        this.departmentName = ticket.getDepartment() != null ? ticket.getDepartment().getDepartmentName() : "";
        this.priorityId = ticket.getPriority() != null ? ticket.getPriority().getId() : null;
        this.priorityName = ticket.getPriority() != null ? ticket.getPriority().getName() : "";
        this.statusId = ticket.getStatus() != null ? ticket.getStatus().getId() : null;
        this.statusName = ticket.getStatus() != null ? ticket.getStatus().getName() : "";
        this.slaId = ticket.getSla() != null ? ticket.getSla().getSlaID() : null;
        this.slaName = ticket.getSla() != null ? ticket.getSla().getSlaName() : "";
        this.slaHours = null; // SLA class doesn't have hours, will need to be calculated differently
        
        // Initialize collections
        this.comments = new ArrayList<>();
        this.attachments = new ArrayList<>();
        this.ticketHistory = new ArrayList<>();
        
        // Calculate SLA metrics based on priority if available
        if (ticket.getPriority() != null && ticket.getPriority().getSlaHours() != null && this.creationDate != null) {
            this.slaHours = ticket.getPriority().getSlaHours();
            LocalDateTime deadline = this.creationDate.plusHours(this.slaHours);
            this.slaDeadline = deadline;
            this.slaBreached = LocalDateTime.now().isAfter(deadline);
            if (!this.slaBreached) {
                this.hoursUntilBreach = (int) java.time.Duration.between(LocalDateTime.now(), deadline).toHours();
            } else {
                this.hoursUntilBreach = 0;
            }
        }
    }

    // Getters and Setters
    public Long getTicketID() {
        return ticketID;
    }

    public void setTicketID(Long ticketID) {
        this.ticketID = ticketID;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public Long getRequesterId() {
        return requesterId;
    }

    public void setRequesterId(Long requesterId) {
        this.requesterId = requesterId;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public void setRequesterName(String requesterName) {
        this.requesterName = requesterName;
    }

    public String getRequesterEmail() {
        return requesterEmail;
    }

    public void setRequesterEmail(String requesterEmail) {
        this.requesterEmail = requesterEmail;
    }

    public Long getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(Long technicianId) {
        this.technicianId = technicianId;
    }

    public String getTechnicianName() {
        return technicianName;
    }

    public void setTechnicianName(String technicianName) {
        this.technicianName = technicianName;
    }

    public String getTechnicianEmail() {
        return technicianEmail;
    }

    public void setTechnicianEmail(String technicianEmail) {
        this.technicianEmail = technicianEmail;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public Long getPriorityId() {
        return priorityId;
    }

    public void setPriorityId(Long priorityId) {
        this.priorityId = priorityId;
    }

    public String getPriorityName() {
        return priorityName;
    }

    public void setPriorityName(String priorityName) {
        this.priorityName = priorityName;
    }

    public Long getStatusId() {
        return statusId;
    }

    public void setStatusId(Long statusId) {
        this.statusId = statusId;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public Long getSlaId() {
        return slaId;
    }

    public void setSlaId(Long slaId) {
        this.slaId = slaId;
    }

    public String getSlaName() {
        return slaName;
    }

    public void setSlaName(String slaName) {
        this.slaName = slaName;
    }

    public Integer getSlaHours() {
        return slaHours;
    }

    public void setSlaHours(Integer slaHours) {
        this.slaHours = slaHours;
    }

    public List<CommentDTO> getComments() {
        return comments;
    }

    public void setComments(List<CommentDTO> comments) {
        this.comments = comments;
    }

    public List<AttachmentDTO> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<AttachmentDTO> attachments) {
        this.attachments = attachments;
    }

    public List<TicketHistoryDTO> getTicketHistory() {
        return ticketHistory;
    }

    public void setTicketHistory(List<TicketHistoryDTO> ticketHistory) {
        this.ticketHistory = ticketHistory;
    }

    public boolean isSlaBreached() {
        return slaBreached;
    }

    public void setSlaBreached(boolean slaBreached) {
        this.slaBreached = slaBreached;
    }

    public LocalDateTime getSlaDeadline() {
        return slaDeadline;
    }

    public void setSlaDeadline(LocalDateTime slaDeadline) {
        this.slaDeadline = slaDeadline;
    }

    public Integer getHoursUntilBreach() {
        return hoursUntilBreach;
    }

    public void setHoursUntilBreach(Integer hoursUntilBreach) {
        this.hoursUntilBreach = hoursUntilBreach;
    }
}
