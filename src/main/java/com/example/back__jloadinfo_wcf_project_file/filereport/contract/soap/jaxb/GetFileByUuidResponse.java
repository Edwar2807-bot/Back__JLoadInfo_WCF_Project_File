package com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap.jaxb;

import jakarta.xml.bind.annotation.*;
import com.example.back__jloadinfo_wcf_project_file.filereport.contract.dto.FileReportDto;

@XmlRootElement(
        name = "GetFileByUuidResponse",
        namespace = "http://project.example.com/file-report/soap"
)
@XmlAccessorType(XmlAccessType.FIELD)
public class GetFileByUuidResponse {

    @XmlElement
    private FileReportDto file;

    public FileReportDto getFile() { return file; }
    public void setFile(FileReportDto file) { this.file = file; }
}