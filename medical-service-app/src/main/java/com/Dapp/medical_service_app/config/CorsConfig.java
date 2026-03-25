package com.Dapp.medical_service_app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                // Enable CORS for all routes under /api/*
                registry.addMapping("/**")
                        .allowedOrigins("*")  // Your React frontend URL
                        .allowedMethods("GET", "POST", "PUT", "DELETE")  // Allow specific methods
                        .allowedHeaders("*");  // Allow any header
            }
        };
    }
}
