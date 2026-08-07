package com.aimil.movieAPI;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;

@Configuration
public class MongoConfig extends AbstractMongoClientConfiguration {

    @Value("${MONGO_USERNAME}")
    private String username;

    @Value("${MONGO_PASSWORD}")
    private String password;

    @Value("${MONGO_CLUSTER}")
    private String cluster;

    @Value("${MONGO_DATABASE}")
    private String databaseName;

    @Override
    protected String getDatabaseName() {
        return databaseName;
    }

    @Override
    public MongoClient mongoClient() {
        String mongoUri = String.format(
                "mongodb+srv://%s:%s@%s/%s?retryWrites=true&w=majority",
                username, password, cluster, databaseName
        );
        return MongoClients.create(mongoUri);
    }

}