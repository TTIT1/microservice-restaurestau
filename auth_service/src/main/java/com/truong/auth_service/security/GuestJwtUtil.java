package com.truong.auth_service.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.time.Duration;
import java.util.Date;
import java.util.UUID;

@Component
public class GuestJwtUtil {

    @Value("${jwt.guest.secret}")
    private String guestSecret;

    private Key guestKey;

    private static final long ACCESS_TOKEN_EXP_GUEST = Duration.ofHours(24).toMillis();

    @PostConstruct
    public void init() {
        this.guestKey = Keys.hmacShaKeyFor(guestSecret.getBytes());
    }

//  

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) guestKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractQrToken(String token) {
        return extractAllClaims(token).getSubject();
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    public Long extractTableId(String token) {
        return extractAllClaims(token).get("id", Long.class);
    }

    public String extractTableName(String token) {
        return extractAllClaims(token).get("name", String.class);
    }

    public Long extractBranchId(String token) {
        return extractAllClaims(token).get("branchId", Long.class);
    }

    public String extractBranchName(String token) {
        return extractAllClaims(token).get("branchName", String.class);
    }

    public String extractJti(String token) {
        return extractAllClaims(token).getId();
    }

    public boolean isTokenValid(String token) {
        try {
            Claims claims = extractAllClaims(token);
            return !isExpired(claims) && "ROLE_GUEST".equals(claims.get("role", String.class));
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isExpired(Claims claims) {
        return claims.getExpiration().before(new Date());
    }

    public long getRemainingTime(String token) {
        Claims claims = extractAllClaims(token);
        return (claims.getExpiration().getTime() - System.currentTimeMillis()) / 1000;
    }

    public GuestPrincipal getCurrentGuestPrincipal() {
        return (GuestPrincipal) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }

    public Long getCurrentTableId() {
        return getCurrentGuestPrincipal().getTableId();
    }
    public String getCurrentRole() {
        return getCurrentGuestPrincipal().getRole();
    }
    public Long getCurrentBranchId() {
        return getCurrentGuestPrincipal().getBranchId();
    }
}
