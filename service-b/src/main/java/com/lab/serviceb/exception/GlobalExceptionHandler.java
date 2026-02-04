package com.lab.serviceb.exception;

import com.lab.serviceb.filter.RequestLoggingFilter;
import com.lab.serviceb.service.ServiceAClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.client.RestClientException;

import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.Map;

/**
 * Global Exception Handler
 * Ensures all errors return JSON responses (not HTML)
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(
            IllegalArgumentException ex) {
        logger.error("Illegal argument: {}", ex.getMessage(), ex);
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        error.put("statusCode", String.valueOf(HttpStatus.BAD_REQUEST.value()));
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler({RestClientResponseException.class, RestClientException.class})
    public ResponseEntity<Map<String, String>> handleRestClientError(
            RestClientResponseException ex) {
        logger.error("Error calling Service A: {}", ex.getMessage(), ex);
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        error.put("statusCode", String.valueOf(HttpStatus.SERVICE_UNAVAILABLE.value()));
        return ResponseEntity.status(503).body(error);
    }

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<Map<String, String>> handleConnectionError(
            ResourceAccessException ex) {

        Throwable cause = ex.getCause();
        String errorMessage = "Connection refused to Service A";

        if (cause instanceof SocketTimeoutException) {
            errorMessage = "Request timeout from Service A";
            logger.error("Request timeout: {}", ex.getMessage(), ex);
        } else if (cause != null && cause.getMessage() != null) {
            errorMessage = cause.getMessage();
            logger.error("Service A connection error: {}", cause.getMessage(), ex);
        } else {
            logger.error("Service A connection error: {}", ex.getMessage(), ex);
        }

        Map<String, String> error = new HashMap<>();
        error.put("error", errorMessage);
        error.put("statusCode", String.valueOf(HttpStatus.SERVICE_UNAVAILABLE.value()));
        return ResponseEntity.status(503).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGenericException(
            Exception ex) {
        logger.error("Internal server error: {}", ex.getMessage(), ex);
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        error.put("statusCode", String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()));
        return ResponseEntity.status(500).body(error);
    }
}