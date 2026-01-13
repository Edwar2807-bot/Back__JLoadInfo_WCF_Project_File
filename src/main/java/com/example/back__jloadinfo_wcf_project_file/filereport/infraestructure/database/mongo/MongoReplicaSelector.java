package com.example.back__jloadinfo_wcf_project_file.filereport.infraestructure.database.mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MongoReplicaSelector {

    private final List<MongoReplica> replicas = new ArrayList<>();
    private final String databaseName;

    public MongoReplicaSelector(MongoProperties props) {
        this.databaseName = props.getDatabase();

        for (String uri : props.getReadReplicas()) {
            replicas.add(new MongoReplica(uri));
        }
    }

    public MongoDatabase getDatabase() {
        for (MongoReplica r : replicas) {
            if (r.isCircuitOpen()) continue;

            try {
                MongoClient client = MongoClients.create(r.getUri());
                MongoDatabase db = client.getDatabase(databaseName);

                // ping como en tu .NET
                db.runCommand(new Document("ping", 1));

                r.recordSuccess();
                return db;
            } catch (Exception ex) {
                r.recordFailure();
            }
        }

        throw new RuntimeException("No hay réplicas Mongo disponibles (circuit abierto o caídas).");
    }
}