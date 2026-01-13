package com.example.back__jloadinfo_wcf_project_file.filereport.infraestructure.database.mysql;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "app.mysql")
public class MySqlProperties {
    private List<String> readReplicas;
    private String username;
    private String password;

    public List<String> getReadReplicas() { return readReplicas; }
    public void setReadReplicas(List<String> readReplicas) { this.readReplicas = readReplicas; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
