package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    
    // Find comments by ticket ID
    List<Comment> findByTicketTicketID(Long ticketID);
    
    // Find comments by commenter ID
    List<Comment> findByCommenterUserID(Long userID);
}
