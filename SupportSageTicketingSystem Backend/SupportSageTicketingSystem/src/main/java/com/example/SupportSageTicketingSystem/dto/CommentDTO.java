package com.example.SupportSageTicketingSystem.dto;

import java.time.LocalDateTime;
import com.example.SupportSageTicketingSystem.model.Comment;

public class CommentDTO {
    private Long commentID;
    private Long ticketID;
    private Long commenterID;
    private String content;
    private LocalDateTime commentDate;
    private Boolean isInternal;

    // Default constructor
    public CommentDTO() {}

    // Constructor with parameters
    public CommentDTO(Long commentID, Long ticketID, Long commenterID, String content, LocalDateTime commentDate) {
        this.commentID = commentID;
        this.ticketID = ticketID;
        this.commenterID = commenterID;
        this.content = content;
        this.commentDate = commentDate;
        this.isInternal = false;
    }

    public CommentDTO(Long commentID, Long ticketID, Long commenterID, String content, LocalDateTime commentDate, Boolean isInternal) {
        this.commentID = commentID;
        this.ticketID = ticketID;
        this.commenterID = commenterID;
        this.content = content;
        this.commentDate = commentDate;
        this.isInternal = isInternal != null ? isInternal : false;
    }

    // Constructor to create a CommentDTO from a Comment entity
    public CommentDTO(Comment comment) {
        this.commentID = comment.getCommentID();
        this.ticketID = comment.getTicket().getTicketID();
        this.commenterID = comment.getCommenter().getUserID();
        this.content = comment.getContent();
        this.commentDate = comment.getCommentDate();
        this.isInternal = comment.getInternal();
    }

    // Getters and Setters
    public Long getCommentID() {
        return commentID;
    }

    public void setCommentID(Long commentID) {
        this.commentID = commentID;
    }

    public Long getTicketID() {
        return ticketID;
    }

    public void setTicketID(Long ticketID) {
        this.ticketID = ticketID;
    }

    public Long getCommenterID() {
        return commenterID;
    }

    public void setCommenterID(Long commenterID) {
        this.commenterID = commenterID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCommentDate() {
        return commentDate;
    }

    public void setCommentDate(LocalDateTime commentDate) {
        this.commentDate = commentDate;
    }

    public Boolean getInternal() {
        return isInternal;
    }

    public void setInternal(Boolean aBoolean) {
        isInternal = aBoolean;
    }
}
