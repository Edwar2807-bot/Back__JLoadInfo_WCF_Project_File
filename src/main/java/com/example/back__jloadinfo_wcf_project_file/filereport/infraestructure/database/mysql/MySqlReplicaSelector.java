package com.example.back__jloadinfo_wcf_project_file.filereport.infraestructure.database.mysql;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.List;


@Component
public class MySqlReplicaSelector {

    private final List<MySqlReplica> replicas = new ArrayList<>();
    private final String username;
    private final String password;

    public MySqlReplicaSelector(MySqlProperties props) {
        this.username = props.getUsername();
        this.password = props.getPassword();

        for (String url : props.getReadReplicas()) {
            replicas.add(new MySqlReplica(url));
        }
    }

    public Connection getConnection() {
        // round-robin simple
        for (int i = 0; i < replicas.size(); i++) {
            MySqlReplica r = replicas.get(i);

            if (r.isCircuitOpen()) continue;

            try {
                Connection conn = DriverManager.getConnection(r.getJdbcUrl(), username, password);
                r.recordSuccess();
                return conn;
            } catch (Exception ex) {
                r.recordFailure();
            }
        }

        throw new RuntimeException("No hay réplicas MySQL disponibles (circuit abierto o caídas).");
    }
}