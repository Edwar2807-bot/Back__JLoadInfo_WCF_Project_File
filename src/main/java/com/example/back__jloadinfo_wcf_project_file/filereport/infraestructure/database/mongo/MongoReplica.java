package com.example.back__jloadinfo_wcf_project_file.filereport.infraestructure.database.mongo;

public class MongoReplica {
    private final String uri;
    private int failures = 0;
    private long circuitOpenUntilEpochMs = 0L;

    public MongoReplica(String uri) {
        this.uri = uri;
    }

    public String getUri() { return uri; }

    public boolean isCircuitOpen() {
        return System.currentTimeMillis() < circuitOpenUntilEpochMs;
    }

    public void recordSuccess() {
        failures = 0;
        circuitOpenUntilEpochMs = 0L;
    }

    public void recordFailure() {
        failures++;
        if (failures >= 3) {
            circuitOpenUntilEpochMs = System.currentTimeMillis() + 30_000;
        }
    }
}