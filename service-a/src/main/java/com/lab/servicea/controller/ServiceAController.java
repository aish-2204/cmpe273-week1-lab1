package com.lab.servicea.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Service A Controller - Handles health and echo requests
 */
@RestController
public class ServiceAController {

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
        response.put("service", "A");
        return ResponseEntity.ok(response);
    }

    /**
     * Echo Endpoint
     * GET /echo?msg=...
     *
     * @param msg the message to echo (required)
     * @return 200 OK with echoed message or 400 if msg is missing/empty
     */
    @GetMapping("/echo")
    public ResponseEntity<Map<String, String>> echo(
            @RequestParam(value = "msg", required = false) String msg) {

        // Validate msg parameter
        if (msg == null || msg.trim().isEmpty()) {
            throw new IllegalArgumentException("Parameter 'msg' is required and must not be empty");
        }

        Map<String, String> response = new HashMap<>();
        response.put("service", "A");
        response.put("echo", msg);
        return ResponseEntity.ok(response);
    }

}