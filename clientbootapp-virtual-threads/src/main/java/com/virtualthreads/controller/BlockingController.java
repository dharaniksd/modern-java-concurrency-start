package com.virtualthreads.controller;


import com.virtualthreads.client.RemoteServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BlockingController {
    private static final Logger log = LoggerFactory.getLogger(RemoteServiceClient.class);

    private final RemoteServiceClient remoteServiceClient;

    public BlockingController(RemoteServiceClient remoteServiceClient) {
        this.remoteServiceClient = remoteServiceClient;
    }


    @GetMapping("/blocking/{seconds}")
    public ResponseEntity<String> block(@PathVariable("seconds") Integer seconds) throws InterruptedException {
        log.info("Received request to block for {} seconds", seconds);
        String response = remoteServiceClient.invokeBlockingService(seconds);

        log.info("Received response from remote service: {}", response);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/currentThread")
    public String currentThread() throws InterruptedException {

        return Thread.currentThread().toString();
    }

}
