//package com.demo.corsdemo.config;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.lang.NonNull;
//import org.springframework.web.servlet.config.annotation.CorsRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//@Configuration
//public class CorsConfig implements WebMvcConfigurer {
//
//    private static final Logger log = LoggerFactory.getLogger(CorsConfig.class);
//
//    @Value("${app.cors.enabled:false}")
//    private boolean corsEnabled;
//
//    @Value("${app.cors.allowed-origin:http://localhost:3000}")
//    private String allowedOrigin;
//
//    @Value("${app.cors.allow-credentials:false}")
//    private boolean allowCredentials;
//
//    @Override
//    public void addCorsMappings(@NonNull CorsRegistry registry) {
//        if (!corsEnabled) {
//            log.warn("CORS is DISABLED. Frontend browser calls from another origin will be blocked by browser policy.");
//            return;
//        }
//
//        log.info("CORS is ENABLED. Allowed origin: {}, allowCredentials: {}", allowedOrigin, allowCredentials);
//        registry.addMapping("/products")
//                .allowedOrigins(allowedOrigin)
//                .allowedMethods("GET")
//                .allowedHeaders("*")
//                .allowCredentials(allowCredentials)
//                .maxAge(3600);
//    }
//}
