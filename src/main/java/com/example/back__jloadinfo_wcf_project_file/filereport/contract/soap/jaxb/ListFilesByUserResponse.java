package com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap.jaxb;

import com.example.back__jloadinfo_wcf_project_file.filereport.contract.dto.FileReportDto;
import jakarta.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(
        name = "ListFilesByUserResponse",
        namespace = "http://project.example.com/file-report/soap"
)
@XmlAccessorType(XmlAccessType.FIELD)
public class ListFilesByUserResponse {

    @XmlElement(name = "file")
    private List<FileReportDto> files = new ArrayList<>();

    public List<FileReportDto> getFiles() {
        return files;
    }
}