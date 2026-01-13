package com.example.back__jloadinfo_wcf_project_file.filereport.contract.dto;

import java.time.LocalDateTime;
public class FileReportDto {
    // MySQL
    private String uuid;
    private String fileName;
    private String originalName;
    private String contentType;
    private long fileSize;
    private String username;
    private String userEmail;
    private String userMetadataJson;
    private LocalDateTime createdAt;

    // Pipeline (Mongo)
    private Boolean decryptValidationOk;
    private String encryptionAlgorithm;
    private String sha256Original;
    private String sha256Decrypted;
    private LocalDateTime processedAt;

    // Error control (regla: no romper SOAP)
    private boolean error;
    private String errorMessage;

    // getters/setters
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getOriginalName() { return originalName; }
    public void setOriginalName(String originalName) { this.originalName = originalName; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public long getFileSize() { return fileSize; }
    public void setFileSize(long fileSize) { this.fileSize = fileSize; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getUserMetadataJson() { return userMetadataJson; }
    public void setUserMetadataJson(String userMetadataJson) { this.userMetadataJson = userMetadataJson; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public Boolean getDecryptValidationOk() { return decryptValidationOk; }
    public void setDecryptValidationOk(Boolean decryptValidationOk) { this.decryptValidationOk = decryptValidationOk; }

    public String getEncryptionAlgorithm() { return encryptionAlgorithm; }
    public void setEncryptionAlgorithm(String encryptionAlgorithm) { this.encryptionAlgorithm = encryptionAlgorithm; }

    public String getSha256Original() { return sha256Original; }
    public void setSha256Original(String sha256Original) { this.sha256Original = sha256Original; }

    public String getSha256Decrypted() { return sha256Decrypted; }
    public void setSha256Decrypted(String sha256Decrypted) { this.sha256Decrypted = sha256Decrypted; }

    public LocalDateTime getProcessedAt() { return processedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }

    public boolean isError() { return error; }
    public void setError(boolean error) { this.error = error; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}
