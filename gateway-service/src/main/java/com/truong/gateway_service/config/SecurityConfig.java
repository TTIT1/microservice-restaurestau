package com.truong.gateway_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        http
                .csrf(csrf -> csrf.disable())
                .httpBasic(httpBasic -> httpBasic.disable()) // ← tắt basic auth
                .formLogin(formLogin -> formLogin.disable()) // ← tắt form login
                .authorizeExchange(auth -> auth
                        .anyExchange().permitAll() // Gateway tự lo bằng AuthGatewayFilter
                );

        return http.build();
    }
}