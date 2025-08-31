package com.example.SupportSageTicketingSystem.dto;

import com.example.SupportSageTicketingSystem.model.Attachment;
import java.time.LocalDateTime;

public class AttachmentDTO {
    private Long attachmentID;
    private Long ticketID;
    private String fileName;
    private String fileType;
    private String filePath;
    private Long fileSize;
    private Long uploaderID;
    private LocalDateTime uploadDate;

    // Default constructor
    public AttachmentDTO() {}

    // Constructor with parameters
    public AttachmentDTO(Long attachmentID, Long ticketID, String fileName, String fileType, 
                        String filePath, Long fileSize, Long uploaderID, LocalDateTime uploadDate) {
        this.attachmentID = attachmentID;
        this.ticketID = ticketID;
        this.fileName = fileName;
        this.fileType = fileType;
        this.filePath = filePath;
        this.fileSize = fileSize;
        this.uploaderID = uploaderID;
        this.uploadDate = uploadDate;
    }

    // Add this constructor
    public AttachmentDTO(Attachment attachment) {
        this.attachmentID = attachment.getAttachmentID();
        this.ticketID = attachment.getTicket().getTicketID();
        this.fileName = attachment.getFileName();
        this.fileType = attachment.getFileType();
        this.filePath = attachment.getFilePath();
        this.fileSize = attachment.getFileSize();
        this.uploaderID = attachment.getUploader().getUserID();
        this.uploadDate = attachment.getUploadDate();
    }

    // Getters and Setters
    public Long getAttachmentID() {
        return attachmentID;
    }

    public void setAttachmentID(Long attachmentID) {
        this.attachmentID = attachmentID;
    }

    public Long getTicketID() {
        return ticketID;
    }

    public void setTicketID(Long ticketID) {
        this.ticketID = ticketID;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public Long getUploaderID() {
        return uploaderID;
    }

    public void setUploaderID(Long uploaderID) {
        this.uploaderID = uploaderID;
    }

    public LocalDateTime getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(LocalDateTime uploadDate) {
        this.uploadDate = uploadDate;
    }
}
