package com.example.back__jloadinfo_wcf_project_file.filereport.infraestructure.database.mysql;

public class MySqlReplica {
    private final String jdbcUrl;
    private int failures = 0;
    private long circuitOpenUntilEpochMs = 0L;

    public MySqlReplica(String jdbcUrl) {
        this.jdbcUrl = jdbcUrl;
    }

    public String getJdbcUrl() { return jdbcUrl; }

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
            // igual que tu .NET: 30s
            circuitOpenUntilEpochMs = System.currentTimeMillis() + 30_000;
        }
    }
}
