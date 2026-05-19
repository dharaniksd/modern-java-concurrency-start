package com.virtualthreads.client;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RemoteServiceClient {

    private RestClient restClient;

    RemoteServiceClient(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    private static final Logger log = LoggerFactory.getLogger(RemoteServiceClient.class);

    public String invokeBlockingService(Integer seconds) {
        log.info("Invoking blocking service for {} seconds", seconds);
        return restClient.get()
                .uri("http://127.0.0.1:8085/remote/{seconds}", seconds)
                .retrieve()
                .toEntity(String.class)
                .getBody();
    }
}
