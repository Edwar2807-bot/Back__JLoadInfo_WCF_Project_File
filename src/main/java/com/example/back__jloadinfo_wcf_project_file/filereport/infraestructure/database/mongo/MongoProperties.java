package com.example.back__jloadinfo_wcf_project_file.filereport.infraestructure.database.mongo;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "app.mongo")
public class MongoProperties {
    private List<String> readReplicas;
    private String database;

    public List<String> getReadReplicas() {
        return readReplicas;
    }

    public void setReadReplicas(List<String> readReplicas) {
        this.readReplicas = readReplicas;
    }

    public String getDatabase() {
        return database;
    }

    public void setDatabase(String database) {
        this.database = database;
    }
}
