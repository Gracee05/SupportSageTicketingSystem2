package com.example.SupportSageTicketingSystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long commentID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commenter_id", nullable = false)
    private User commenter;

    @Column(nullable = false, length = 2000)
    private String content;

    @Column(nullable = false)
    private LocalDateTime commentDate;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isInternal = false;

    public Comment() {
    }

    public Comment(Ticket ticket, User commenter, String content, LocalDateTime commentDate) {
        this.ticket = ticket;
        this.commenter = commenter;
        this.content = content;
        this.commentDate = commentDate;
        this.isInternal = false;
    }

    public Comment(Ticket ticket, User commenter, String content, LocalDateTime commentDate, Boolean isInternal) {
        this.ticket = ticket;
        this.commenter = commenter;
        this.content = content;
        this.commentDate = commentDate;
        this.isInternal = isInternal != null ? isInternal : false;
    }

    // Getters and Setters
    public Long getCommentID() {
        return commentID;
    }

    public void setCommentID(Long commentID) {
        this.commentID = commentID;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public User getCommenter() {
        return commenter;
    }

    public void setCommenter(User commenter) {
        this.commenter = commenter;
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

    public void setInternal(Boolean internal) {
        isInternal = internal;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Comment comment = (Comment) o;
        return commentID.equals(comment.commentID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(commentID);
    }

    @Override
    public String toString() {
        return "Comment{" +
               "commentID=" + commentID +
               ", content='" + content + '\'' +
               ", commentDate=" + commentDate +
               '}';
    }
}
