package com.example.back__jloadinfo_wcf_project_file.filereport.mapper;

import com.example.back__jloadinfo_wcf_project_file.filereport.contract.dto.FileReportDto;
import com.example.back__jloadinfo_wcf_project_file.filereport.data.mongo.ProcessedFileMetadataDocument;
import com.example.back__jloadinfo_wcf_project_file.filereport.data.mysql.FileDocumentEntity;

public class FileReportMapper {

    public static FileReportDto toDto(FileDocumentEntity mysql, ProcessedFileMetadataDocument mongo) {
        FileReportDto dto = new FileReportDto();

        // MySQL
        dto.setUuid(mysql.getUuid());
        dto.setFileName(mysql.getFileName());
        dto.setOriginalName(mysql.getOriginalName());
        dto.setContentType(mysql.getContentType());
        dto.setFileSize(mysql.getFileSize());
        dto.setUsername(mysql.getUsername());
        dto.setUserEmail(mysql.getUserEmail());
        dto.setUserMetadataJson(mysql.getAdditionalMetadata());
        dto.setCreatedAt(mysql.getCreatedAt());

        // Mongo (opcional)
        if (mongo != null) {
            dto.setDecryptValidationOk(mongo.isDecryptValidationOk());
            dto.setEncryptionAlgorithm(mongo.getEncryptionAlgorithm());
            dto.setSha256Original(mongo.getSha256Original());
            dto.setSha256Decrypted(mongo.getSha256Decrypted());
            dto.setProcessedAt(mongo.getProcessedAt());
        }

        dto.setError(false);
        dto.setErrorMessage(null);

        return dto;
    }
}