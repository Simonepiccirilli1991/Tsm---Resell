package com.tsm.resell.db.configuration;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class TracingConfiguration extends OncePerRequestFilter {

    private static final String TRACING_ID_KEY = "tracingId";


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // Generate tracingId (or reuse from header if already provided)
        String tracingId = request.getHeader(TRACING_ID_KEY);
        if (ObjectUtils.isEmpty(tracingId)) {
            tracingId = UUID.randomUUID().toString();
        }

        // Put into MDC for logging
        MDC.put(TRACING_ID_KEY, tracingId);

        try {
            // (Optional) also expose tracingId in response header
            response.setHeader(TRACING_ID_KEY, tracingId);

            filterChain.doFilter(request, response);
        } finally {
            // Cleanup MDC to avoid leaks
            MDC.remove(TRACING_ID_KEY);
        }
    }
}
