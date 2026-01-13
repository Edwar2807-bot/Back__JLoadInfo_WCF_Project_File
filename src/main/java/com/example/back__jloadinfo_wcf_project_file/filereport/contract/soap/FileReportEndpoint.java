package com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap;

import com.example.back__jloadinfo_wcf_project_file.filereport.contract.dto.FileReportDto;
import com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap.jaxb.GetFileByUuidRequest;
import com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap.jaxb.GetFileByUuidResponse;
import com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap.jaxb.ListFilesByUserRequest;
import com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap.jaxb.ListFilesByUserResponse;
import com.example.back__jloadinfo_wcf_project_file.filereport.service.FileReportService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class FileReportEndpoint {

    private static final String NAMESPACE =
            "http://project.example.com/file-report/soap";

    private final FileReportService fileReportService;

    public FileReportEndpoint(FileReportService fileReportService) {
        this.fileReportService = fileReportService;
    }

    // ==================================================
    // GetFileByUuid
    // ==================================================
    @PayloadRoot(
            namespace = "http://project.example.com/file-report/soap",
            localPart = "GetFileByUuidRequest"
    )
    @ResponsePayload
    public GetFileByUuidResponse getFileByUuid(
            @RequestPayload GetFileByUuidRequest request) {

        System.out.println("UUID recibido = [" + request.getUuid() + "]");

        FileReportDto dto =
                fileReportService.getFileByUuid(request.getUuid());

        GetFileByUuidResponse response = new GetFileByUuidResponse();
        response.setFile(dto);
        return response;
    }

    // ==================================================
    // ListFilesByUser
    // ==================================================
    @PayloadRoot(
            namespace = NAMESPACE,
            localPart = "ListFilesByUserRequest"
    )
    @ResponsePayload
    public ListFilesByUserResponse listFilesByUser(
            @RequestPayload ListFilesByUserRequest request) {

        List<FileReportDto> files =
                fileReportService.listFilesByUser(request.getUserId());

        System.out.println("userId recibido = [" + request.getUserId() + "]");
        System.out.println("Cantidad de files = " + files.size());
        ListFilesByUserResponse response = new ListFilesByUserResponse();
        response.getFiles().addAll(files);
        return response;
    }
}