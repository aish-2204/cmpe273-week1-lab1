package com.lab.serviceb.controller;

import com.lab.serviceb.service.ServiceAClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.Map;

/**
 * Service B Controller
 * Handles health check and Service A echo call
 */
@RestController
public class ServiceBController {

    private static final Logger logger = LoggerFactory.getLogger(ServiceBController.class);

    private final ServiceAClient serviceAClient;

    @Autowired
    public ServiceBController(ServiceAClient serviceAClient) {
        this.serviceAClient = serviceAClient;
    }

    /**
     * Health Check Endpoint
     * GET /health
     *
     * @return 200 OK with status UP
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "ok");
        response.put("service", "B");
        return ResponseEntity.ok(response);
    }

    /**
     * Call Service A Echo Endpoint
     * GET /call-echo?msg=...
     *
     * @param msg the message to echo (required)
     * @return 200 with Service A response, or 400/503 on error
     */
    @GetMapping("/call-echo")
    public ResponseEntity<Map<String, Object>> callEcho(
            @RequestParam(value = "msg", required = false) String msg) {

        // Validate msg parameter
        if (msg == null || msg.trim().isEmpty()) {
            logger.error("Parameter 'msg' is required and must not be empty");
            throw new IllegalArgumentException("msg param is required");
        }

        // Call Service A synchronously
        Map<String, Object> serviceAResponse = serviceAClient.callEcho(msg);

        // Success: wrap Service A response
        Map<String, Object> response = new HashMap<>();
        response.put("service", "B");
        response.put("fromA", serviceAResponse);
        return ResponseEntity.ok(response);
    }
}