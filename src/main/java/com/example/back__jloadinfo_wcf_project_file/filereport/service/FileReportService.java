package com.example.back__jloadinfo_wcf_project_file.filereport.service;

import com.example.back__jloadinfo_wcf_project_file.filereport.contract.dto.FileReportDto;
import com.example.back__jloadinfo_wcf_project_file.filereport.data.mongo.ProcessedFileMetadataReadDao;
import com.example.back__jloadinfo_wcf_project_file.filereport.data.mysql.FileDocumentReadDao;
import com.example.back__jloadinfo_wcf_project_file.filereport.mapper.FileReportMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FileReportService {

    private final FileDocumentReadDao mysqlDao;
    private final ProcessedFileMetadataReadDao mongoDao;

    public FileReportService(FileDocumentReadDao mysqlDao, ProcessedFileMetadataReadDao mongoDao) {
        this.mysqlDao = mysqlDao;
        this.mongoDao = mongoDao;
    }

    public FileReportDto getFileByUuid(String uuid) {
        try {
            var file = mysqlDao.findByUuid(uuid);
            if (file == null) {
                return error("Archivo no encontrado");
            }

            var processed = mongoDao.findByFileTableId(file.getId());
            return FileReportMapper.toDto(file, processed);

        } catch (Exception e) {
            return error("ERROR INTERNO: " + e.getMessage());
        }
    }

    public List<FileReportDto> listFilesByUser(String userId) {
        try {
            var files = mysqlDao.findByUserId(userId);
            return files.stream()
                    .map(f -> FileReportMapper.toDto(f, null))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            return List.of();
        }
    }

    private FileReportDto error(String msg) {
        FileReportDto dto = new FileReportDto();
        dto.setError(true);
        dto.setErrorMessage(msg);
        return dto;
    }
}