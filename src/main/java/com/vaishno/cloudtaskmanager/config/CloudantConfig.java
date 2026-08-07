package com.vaishno.cloudtaskmanager.config;

import com.cloudant.client.api.ClientBuilder;
import com.cloudant.client.api.CloudantClient;
import com.cloudant.client.api.Database;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.URL;

@Configuration
public class CloudantConfig {

    @Value("${cloudant.url}")
    private String url;

    @Value("${cloudant.username}")
    private String username;

    @Value("${cloudant.apikey}")
    private String apiKey;

    @Value("${cloudant.database}")
    private String databaseName;

    @Bean
    public Database database() throws Exception {

        CloudantClient client = ClientBuilder
                .url(new URL(url))
                .iamApiKey(apiKey)
                .build();

        return client.database(databaseName, true);
    }
}