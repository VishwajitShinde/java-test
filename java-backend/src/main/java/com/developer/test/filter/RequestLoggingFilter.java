package com.developer.test.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Filter to log all HTTP requests
 * Logs: HTTP method, request path, response status, and duration
 */
@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        // Record start time
        long startTime = System.currentTimeMillis();

        // Get request details
        String method = request.getMethod();
        String path = request.getRequestURI();

        try {
            // Continue with the request processing
            filterChain.doFilter(request, response);
        } finally {
            // Calculate duration
            long duration = System.currentTimeMillis() - startTime;

            // Get response status
            int status = response.getStatus();

            // Log the request details
            String statusText = getStatusText(status);

            if (status >= 400) {
                // Log errors and client errors with WARN/ERROR level
                if (status >= 500) {
                    logger.error("{} {} -> {} {} ({}ms)", method, path, status, statusText, duration);
                } else {
                    logger.warn("{} {} -> {} {} ({}ms)", method, path, status, statusText, duration);
                }
            } else {
                // Log successful requests with INFO level
                logger.info("{} {} -> {} {} ({}ms)", method, path, status, statusText, duration);
            }
        }
    }

    /**
     * Get human-readable status text
     */
    private String getStatusText(int status) {
        switch (status) {
            case 200: return "OK";
            case 201: return "Created";
            case 204: return "No Content";
            case 400: return "Bad Request";
            case 404: return "Not Found";
            case 500: return "Internal Server Error";
            default: return "";
        }
    }
}
