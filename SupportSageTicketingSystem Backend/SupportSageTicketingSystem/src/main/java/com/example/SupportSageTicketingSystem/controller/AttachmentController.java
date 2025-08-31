package com.example.SupportSageTicketingSystem.controller;

import com.example.SupportSageTicketingSystem.dto.AttachmentDTO;
import com.example.SupportSageTicketingSystem.service.AttachmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attachments")
@CrossOrigin(origins = "*")
public class AttachmentController {

    @Autowired
    private AttachmentService attachmentService;

    // Create Attachment
    @PostMapping
    public ResponseEntity<AttachmentDTO> createAttachment(@RequestBody AttachmentDTO attachmentDTO) {
        try {
            AttachmentDTO createdAttachment = attachmentService.createAttachment(attachmentDTO);
            return new ResponseEntity<>(createdAttachment, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Get Attachment by ID
    @GetMapping("/{id}")
    public ResponseEntity<AttachmentDTO> getAttachmentById(@PathVariable Long id) {
        try {
            AttachmentDTO attachment = attachmentService.getAttachmentById(id);
            return new ResponseEntity<>(attachment, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Get All Attachments
    @GetMapping
    public ResponseEntity<List<AttachmentDTO>> getAllAttachments() {
        try {
            List<AttachmentDTO> attachments = attachmentService.getAllAttachments();
            return new ResponseEntity<>(attachments, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get Attachments by Ticket ID
    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<List<AttachmentDTO>> getAttachmentsByTicketId(@PathVariable Long ticketId) {
        try {
            List<AttachmentDTO> attachments = attachmentService.getAttachmentsByTicketId(ticketId);
            return new ResponseEntity<>(attachments, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Get Attachments by Uploader ID
    @GetMapping("/uploader/{uploaderId}")
    public ResponseEntity<List<AttachmentDTO>> getAttachmentsByUploaderId(@PathVariable Long uploaderId) {
        try {
            List<AttachmentDTO> attachments = attachmentService.getAttachmentsByUploaderId(uploaderId);
            return new ResponseEntity<>(attachments, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Get Attachments by File Type
    @GetMapping("/type/{fileType}")
    public ResponseEntity<List<AttachmentDTO>> getAttachmentsByFileType(@PathVariable String fileType) {
        try {
            List<AttachmentDTO> attachments = attachmentService.getAttachmentsByFileType(fileType);
            return new ResponseEntity<>(attachments, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Update Attachment
    @PutMapping("/{id}")
    public ResponseEntity<AttachmentDTO> updateAttachment(@PathVariable Long id, @RequestBody AttachmentDTO attachmentDTO) {
        try {
            AttachmentDTO updatedAttachment = attachmentService.updateAttachment(id, attachmentDTO);
            return new ResponseEntity<>(updatedAttachment, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete Attachment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttachment(@PathVariable Long id) {
        try {
            attachmentService.deleteAttachment(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
