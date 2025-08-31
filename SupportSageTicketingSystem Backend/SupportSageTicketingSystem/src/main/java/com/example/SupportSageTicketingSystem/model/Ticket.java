package com.example.SupportSageTicketingSystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketID;

    @Column(nullable = false)
    private String subject;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private LocalDateTime creationDate;

    private LocalDateTime dueDate;
    
    @Column(nullable = false)
    private LocalDateTime lastUpdated;

    @ManyToOne
    @JoinColumn(name = "requester_id", nullable = false)
    private User requester;

    @ManyToOne
    @JoinColumn(name = "technician_id")
    private User technician;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    // Removed @ManyToOne and @JoinColumn as Priority is now an enum
    @Column(name = "priority_id", nullable = false)
    @Convert(converter = PriorityConverter.class)
    private Priority priority;

    // Removed @ManyToOne and @JoinColumn as Status is now an enum
    @Column(name = "status_id", nullable = false)
    @Convert(converter = StatusConverter.class)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "sl-id", nullable = false)
    private SLA sla;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Attachment> attachments;

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Comment> comments;

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<TicketHistory> ticketHistory;

    public Ticket() {
    }

    @PrePersist
    protected void onCreate() {
        if (creationDate == null) {
            creationDate = LocalDateTime.now();
        }
        if (lastUpdated == null) {
            lastUpdated = creationDate;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        lastUpdated = LocalDateTime.now();
    }

    public Ticket(String subject, String description, LocalDateTime creationDate, LocalDateTime dueDate, User requester, User technician, Category category, Priority priority, Status status, SLA sla, Department department) {
        this.subject = subject;
        this.description = description;
        this.creationDate = creationDate;
        this.dueDate = dueDate;
        this.lastUpdated = creationDate; // Initialize to creation date
        this.requester = requester;
        this.technician = technician;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.sla = sla;
        this.department = department;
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

    public User getRequester() {
        return requester;
    }

    public void setRequester(User requester) {
        this.requester = requester;
    }

    public User getTechnician() {
        return technician;
    }

    public void setTechnician(User technician) {
        this.technician = technician;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public SLA getSla() {
        return sla;
    }

    public void setSla(SLA sla) {
        this.sla = sla;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Set<Attachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(Set<Attachment> attachments) {
        this.attachments = attachments;
    }

    public Set<Comment> getComments() {
        return comments;
    }

    public void setComments(Set<Comment> comments) {
        this.comments = comments;
    }

    public Set<TicketHistory> getTicketHistory() {
        return ticketHistory;
    }

    public void setTicketHistory(Set<TicketHistory> ticketHistory) {
        this.ticketHistory = ticketHistory;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ticket ticket = (Ticket) o;
        return ticketID.equals(ticket.ticketID);
    }

    @Override
    public int hashCode() {
        return ticketID.hashCode();
    }

    @Override
    public String toString() {
        return "Ticket{" +
               "ticketID=" + ticketID +
               ", subject='" + subject + '\'' +
               ", description='" + description + '\'' +
               ", creationDate=" + creationDate +
               ", dueDate=" + dueDate +
               ", requester=" + requester.getUserID() + // Assuming User has getUserID()
               ", technician=" + (technician != null ? technician.getUserID() : "null") +
               ", category=" + category.getCategoryID() + // Assuming Category has getCategoryId()
               ", priority=" + priority.getId() + // Changed to enum method
               ", status=" + status.getId() + // Changed to enum method
               ", sla=" + sla.getSlaID() + // Assuming SLA has getSlaId()
               ", department=" + department.getDepartmentID() + // Assuming Department has getDepartmentId()
               '}';
    }
}
