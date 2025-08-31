package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.CommentDTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.Comment;
import com.example.SupportSageTicketingSystem.model.Ticket;
import com.example.SupportSageTicketingSystem.model.User;
import com.example.SupportSageTicketingSystem.repository.CommentRepository;
import com.example.SupportSageTicketingSystem.repository.TicketRepository;
import com.example.SupportSageTicketingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    // Create Comment
    public CommentDTO createComment(CommentDTO commentDTO) {
        // Validate that ticket exists
        Ticket ticket = ticketRepository.findById(commentDTO.getTicketID())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + commentDTO.getTicketID()));
        
        // Validate that commenter exists
        User commenter = userRepository.findById(commentDTO.getCommenterID())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + commentDTO.getCommenterID()));
        
        Comment comment = new Comment();
        comment.setTicket(ticket);
        comment.setCommenter(commenter);
        comment.setContent(commentDTO.getContent());
        comment.setCommentDate(commentDTO.getCommentDate() != null ? commentDTO.getCommentDate() : LocalDateTime.now());
        
        Comment savedComment = commentRepository.save(comment);
        return convertToDTO(savedComment);
    }

    // Get Comment by ID
    public CommentDTO getCommentById(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with ID: " + id));
        return convertToDTO(comment);
    }

    // Get All Comments
    public List<CommentDTO> getAllComments() {
        List<Comment> comments = commentRepository.findAll();
        return comments.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Comments by Ticket ID
    public List<CommentDTO> getCommentsByTicketId(Long ticketId) {
        List<Comment> comments = commentRepository.findByTicketTicketID(ticketId);
        return comments.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Comments by Commenter ID
    public List<CommentDTO> getCommentsByCommenterId(Long commenterId) {
        List<Comment> comments = commentRepository.findByCommenterUserID(commenterId);
        return comments.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Update Comment
    public CommentDTO updateComment(Long id, CommentDTO commentDTO) {
        Comment existingComment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with ID: " + id));
        
        // Only allow updating content, not relationships
        existingComment.setContent(commentDTO.getContent());
        
        Comment updatedComment = commentRepository.save(existingComment);
        return convertToDTO(updatedComment);
    }

    // Delete Comment
    public void deleteComment(Long id) {
        if (!commentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Comment not found with ID: " + id);
        }
        commentRepository.deleteById(id);
    }

    // Helper method to convert Entity to DTO
    private CommentDTO convertToDTO(Comment comment) {
        return new CommentDTO(
            comment.getCommentID(),
            comment.getTicket().getTicketID(),
            comment.getCommenter().getUserID(),
            comment.getContent(),
            comment.getCommentDate()
        );
    }
}
