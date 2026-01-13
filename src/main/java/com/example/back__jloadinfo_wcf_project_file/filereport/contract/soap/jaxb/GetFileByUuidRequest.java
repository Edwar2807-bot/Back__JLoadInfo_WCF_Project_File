package com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap.jaxb;

import jakarta.xml.bind.annotation.*;

@XmlRootElement(
        name = "GetFileByUuidRequest",
        namespace = "http://project.example.com/file-report/soap"
)
@XmlAccessorType(XmlAccessType.FIELD)
public class GetFileByUuidRequest {

    @XmlElement(
            name = "uuid",
            namespace = "http://project.example.com/file-report/soap",
            required = true
    )
    private String uuid;

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}