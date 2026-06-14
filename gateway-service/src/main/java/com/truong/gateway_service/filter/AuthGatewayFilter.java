package com.truong.gateway_service.filter;



import com.truong.gateway_service.util.JwtUtil;
import io.jsonwebtoken.Claims;

import jakarta.annotation.PostConstruct;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class AuthGatewayFilter implements GlobalFilter, Ordered {
     JwtUtil jwtUtil;

    @PostConstruct
    void init() {
        System.out.println("=====> JwtUtil injected: " + (jwtUtil != null));
        System.out.println("=====> JwtUtil instance: " + jwtUtil);
    }
    // Các path không cần token
    private static final List<String> PUBLIC_PATHS = List.of(
            "/api/auth/login",
            "/api/auth/register",
            "/api/auth/refresh"
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getPath().toString();

        // Bỏ qua public path
        if (PUBLIC_PATHS.stream().anyMatch(path::startsWith)) {
            return chain.filter(exchange);
        }

        // Lấy token
        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.isTokenValid(token)) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        // Extract claims
        Claims claims = jwtUtil.extractAllClaims(token);
        Long userId = jwtUtil.extractUserId(token);
        String role = jwtUtil.extractRole(token);
        Long tenantId = jwtUtil.extractTenantId(token);
        Long branchId = jwtUtil.extractBranchId(token);
        List<String> permissions = jwtUtil.extractPermissions(token);

        // Inject header vào request
        ServerHttpRequest mutatedRequest = exchange.getRequest()
                .mutate()
                .header("X-User-Id", userId != null ? userId.toString() : "")
                .header("X-User-Role", role != null ? role : "")
                .header("X-Tenant-Id", tenantId != null ? tenantId.toString() : "")
                .header("X-Branch-Id", branchId != null ? branchId.toString() : "")
                .header("X-Permissions", permissions != null ? String.join(",", permissions) : "")
                .build();

        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    @Override
    public int getOrder() {
        return -1; // Chạy trước tất cả filter khác
    }
}