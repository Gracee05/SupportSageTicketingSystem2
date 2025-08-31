package com.example.SupportSageTicketingSystem.dto;

import com.example.SupportSageTicketingSystem.model.TicketHistory;
import java.time.LocalDateTime;

public class TicketHistoryDTO {
    private Long historyID;
    private Long ticketID;
    private LocalDateTime changeDate;
    private Long changedBy;
    private String fieldName;
    private String oldValue;
    private String newValue;

    public TicketHistoryDTO(TicketHistory history) {
        this.historyID = history.getHistoryID();
        this.ticketID = history.getTicket().getTicketID();
        this.fieldName = history.getFieldName();
        this.oldValue = history.getOldValue();
        this.newValue = history.getNewValue();
        this.changedBy = history.getChangedBy().getUserID();
        this.changeDate = history.getChangeDate();
    }

    // Getters and Setters
    public Long getHistoryId() {
        return historyID;
    }

    public void setHistoryId(Long historyId) {
        this.historyID = historyId;
    }

    public LocalDateTime getChangeDate() {
        return changeDate;
    }

    public void setChangeDate(LocalDateTime changeDate) {
        this.changeDate = changeDate;
    }

    public Long getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(Long changedBy) {
        this.changedBy = changedBy;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getOldValue() {
        return oldValue;
    }

    public void setOldValue(String oldValue) {
        this.oldValue = oldValue;
    }

    public String getNewValue() {
        return newValue;
    }

    public void setNewValue(String newValue) {
        this.newValue = newValue;
    }

    // Add missing getter/setter for ticketID
    public Long getTicketID() {
        return ticketID;
    }

    public void setTicketID(Long ticketID) {
        this.ticketID = ticketID;
    }
}
