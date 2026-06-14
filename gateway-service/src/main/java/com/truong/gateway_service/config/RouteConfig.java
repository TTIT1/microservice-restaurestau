package com.truong.gateway_service.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r
                        .path("/api/auth/**")
                        .uri("http://localhost:8081"))
                .route("tenant-service", r -> r
                        .path("/v1/tenant/**", "/v1/branch/**")
                        .uri("http://localhost:8082"))
                .route("menu-service",r->r
                        .path("api/v1/menu")
                        .uri("http://localhost:8083"))

                .build();
    }
}