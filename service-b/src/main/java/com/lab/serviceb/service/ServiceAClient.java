package com.lab.serviceb.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Service A Client
 * Calls Service A endpoints via RestTemplate
 */
@Service
public class ServiceAClient {

    private static final Logger logger = LoggerFactory.getLogger(ServiceAClient.class);

    @Value("${serviceA.baseUrl:http://localhost:8080}")
    private String serviceABaseUrl;

    private final RestTemplate restTemplate;

    @Autowired
    public ServiceAClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Call Service A echo endpoint
     *
     * @param msg the message to echo
     * @return Map with the response from Service A
     */
    public Map<String, Object> callEcho(String msg) {
        logger.info("Calling Service A echo endpoint with msg={}", msg);

        String url = serviceABaseUrl + "/echo?msg=" + msg;

        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);

            logger.info("Service A responded successfully: {}", response);
            return response;
        } catch (Exception e) {
            logger.error("Error calling Service A: {}", e.getMessage(), e);
            throw e;
        }
    }

}