package com.lab.servicea.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Request/Response Logging Filter
 * Logs one line per request with service name, method, path, status, and latency
 */
@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // Record start time
        long startTime = System.currentTimeMillis();

        // Extract request details
        String method = request.getMethod();
        String path = request.getRequestURI();

        try {
            // Process the request
            filterChain.doFilter(request, response);
        } finally {
            // Calculate latency
            long latencyMs = System.currentTimeMillis() - startTime;
            int status = response.getStatus();

            // Log in format: service=A method=GET path=/echo status=200 latencyMs=5
            logger.info("service=A method={} path={} status={} latencyMs={}", method, path, status, latencyMs);
        }
    }

}