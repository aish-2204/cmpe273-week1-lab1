package com.lab.serviceb.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

/**
 * RestTemplate Configuration
 * Configures timeout settings for inter-service communication
 */
@Configuration
public class RestTemplateConfig {

    @Value("${webclient.connect-timeout:5000}")
    private int connectTimeout;

    @Value("${webclient.response-timeout:10000}")
    private int responseTimeout;

    /**
     * Create RestTemplate bean with configured timeouts
     *
     * @param builder the RestTemplateBuilder
     * @return RestTemplate with timeout configuration
     */
    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        // Create SimpleClientHttpRequestFactory with timeout settings
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();

        // Connection timeout (in milliseconds)
        factory.setConnectTimeout(connectTimeout);

        // Read/Response timeout (in milliseconds)
        factory.setReadTimeout(responseTimeout);

        return builder
                .requestFactory(() -> factory)
                .build();
    }

}