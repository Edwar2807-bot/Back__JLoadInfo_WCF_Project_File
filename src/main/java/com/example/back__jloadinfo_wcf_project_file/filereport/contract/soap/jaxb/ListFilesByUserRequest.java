package com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap.jaxb;

import jakarta.xml.bind.annotation.*;

@XmlRootElement(
        name = "ListFilesByUserRequest",
        namespace = "http://project.example.com/file-report/soap"
)
@XmlAccessorType(XmlAccessType.FIELD)
public class ListFilesByUserRequest {

    @XmlElement(
            name = "userId",
            namespace = "http://project.example.com/file-report/soap",
            required = true
    )
    private String userId;

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}