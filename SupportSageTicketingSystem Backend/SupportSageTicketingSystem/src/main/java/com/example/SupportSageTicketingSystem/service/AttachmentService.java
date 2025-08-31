package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.AttachmentDTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.Attachment;
import com.example.SupportSageTicketingSystem.model.Ticket;
import com.example.SupportSageTicketingSystem.model.User;
import com.example.SupportSageTicketingSystem.repository.AttachmentRepository;
import com.example.SupportSageTicketingSystem.repository.TicketRepository;
import com.example.SupportSageTicketingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttachmentService {

    @Autowired
    private AttachmentRepository attachmentRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    // Create Attachment
    public AttachmentDTO createAttachment(AttachmentDTO attachmentDTO) {
        // Validate that ticket exists
        Ticket ticket = ticketRepository.findById(attachmentDTO.getTicketID())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + attachmentDTO.getTicketID()));
        
        // Validate that uploader exists
        User uploader = userRepository.findById(attachmentDTO.getUploaderID())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + attachmentDTO.getUploaderID()));
        
        Attachment attachment = new Attachment();
        attachment.setTicket(ticket);
        attachment.setFileName(attachmentDTO.getFileName());
        attachment.setFileType(attachmentDTO.getFileType());
        attachment.setFilePath(attachmentDTO.getFilePath());
        attachment.setFileSize(attachmentDTO.getFileSize());
        attachment.setUploader(uploader);
        attachment.setUploadDate(attachmentDTO.getUploadDate() != null ? attachmentDTO.getUploadDate() : LocalDateTime.now());
        
        Attachment savedAttachment = attachmentRepository.save(attachment);
        return convertToDTO(savedAttachment);
    }

    // Get Attachment by ID
    public AttachmentDTO getAttachmentById(Long id) {
        Attachment attachment = attachmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attachment not found with ID: " + id));
        return convertToDTO(attachment);
    }

    // Get All Attachments
    public List<AttachmentDTO> getAllAttachments() {
        List<Attachment> attachments = attachmentRepository.findAll();
        return attachments.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Attachments by Ticket ID
    public List<AttachmentDTO> getAttachmentsByTicketId(Long ticketId) {
        List<Attachment> attachments = attachmentRepository.findByTicketTicketID(ticketId);
        return attachments.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Attachments by Uploader ID
    public List<AttachmentDTO> getAttachmentsByUploaderId(Long uploaderId) {
        List<Attachment> attachments = attachmentRepository.findByUploaderUserID(uploaderId);
        return attachments.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Attachments by File Type
    public List<AttachmentDTO> getAttachmentsByFileType(String fileType) {
        List<Attachment> attachments = attachmentRepository.findByFileType(fileType);
        return attachments.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Update Attachment
    public AttachmentDTO updateAttachment(Long id, AttachmentDTO attachmentDTO) {
        Attachment existingAttachment = attachmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attachment not found with ID: " + id));
        
        // Only allow updating file metadata, not relationships
        existingAttachment.setFileName(attachmentDTO.getFileName());
        existingAttachment.setFileType(attachmentDTO.getFileType());
        existingAttachment.setFilePath(attachmentDTO.getFilePath());
        existingAttachment.setFileSize(attachmentDTO.getFileSize());
        
        Attachment updatedAttachment = attachmentRepository.save(existingAttachment);
        return convertToDTO(updatedAttachment);
    }

    // Delete Attachment
    public void deleteAttachment(Long id) {
        if (!attachmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Attachment not found with ID: " + id);
        }
        attachmentRepository.deleteById(id);
    }

    // Helper method to convert Entity to DTO
    private AttachmentDTO convertToDTO(Attachment attachment) {
        return new AttachmentDTO(
            attachment.getAttachmentID(),
            attachment.getTicket().getTicketID(),
            attachment.getFileName(),
            attachment.getFileType(),
            attachment.getFilePath(),
            attachment.getFileSize(),
            attachment.getUploader().getUserID(),
            attachment.getUploadDate()
        );
    }
}
