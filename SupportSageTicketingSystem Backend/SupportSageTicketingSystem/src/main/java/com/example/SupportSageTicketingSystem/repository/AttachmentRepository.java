package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttachmentRepository extends JpaRepository<Attachment, Long> {
    
    // Find attachments by ticket ID
    List<Attachment> findByTicketTicketID(Long ticketID);
    
    // Find attachments by uploader ID
    List<Attachment> findByUploaderUserID(Long userID);
    
    // Find attachments by file type
    List<Attachment> findByFileType(String fileType);
}
