package com.demo.corsdemo.config;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OriginLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(OriginLoggingFilter.class);

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain)
            throws ServletException, IOException {
        String origin = request.getHeader("Origin");
        if (origin != null) {
            log.info("Incoming request - method: {}, path: {}, origin: {}", request.getMethod(), request.getRequestURI(), origin);
        }
        filterChain.doFilter(request, response);
    }
}
