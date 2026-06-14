package com.truong.auth_service.security;

import com.truong.auth_service.model.User;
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
import java.util.List;
import java.util.UUID;

@Component
public class JwtUtil {

    @Value("${jwt.guest.secret}")
    private String guest;



    @Value("${jwt.secret}")
    private String secret;

    private Key key;

    private final long ACCESS_TOKEN_EXP = Duration.ofMinutes(15).toMillis();
    private final long REFRESH_TOKEN_EXP = Duration.ofDays(7).toMillis();

    private final long ACCESS_TOKEN_EXP_GUEST = Duration.ofHours(24).toMillis();

    @PostConstruct
    public void init() {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
    }

    // ================= ACCESS TOKEN =================

//    public String generateAccessGuestToken(RestaurantTable restaurantTable){
//        return Jwts.builder()
//                .subject(restaurantTable.getQrToken())
//                .issuedAt(new Date())
//                .id(UUID.randomUUID().toString())
//                .expiration(new Date(System.currentTimeMillis()+ACCESS_TOKEN_EXP_GUEST) )
//                .claim("role", "ROLE_GUEST")
//                .claim("id",restaurantTable.getId())
//                .claim("name",restaurantTable.getName())
//                .claim("branchId", restaurantTable.getBranch().getId())
//                .claim("branchName",restaurantTable.getBranch().getName())
//                .signWith(key)
//                .compact();
//    }

    public String generateAccessToken(User user ,   Long branchId ) {

        Long tenantId = user.getTenantId();

        List<String> permissions = user.getRole().getRolePermissions()
                .stream()
                .map(rp -> rp.getPermission().getCode())
                .toList();

        return Jwts.builder()
                .subject(user.getUsername())
                .issuedAt(new Date())
                .id(UUID.randomUUID().toString())
                .issuer("restaurant-saas")
                .expiration(new Date(System.currentTimeMillis() + ACCESS_TOKEN_EXP))
                .claim("userId", user.getId())
                .claim("role", user.getRole().getName())
                .claim("tenantId", tenantId)
                .claim("branchId", branchId)
                .claim("permissions", permissions)
                .signWith(key)
                .compact();
    }



    // ================= REFRESH TOKEN =================

    public String generateRefreshToken(User user  ,Long branchId ) {
        return Jwts.builder()
                .subject(user.getUsername())
                .issuedAt(new Date())
                .id(UUID.randomUUID().toString())
                .issuer("restaurant-refresh")
                .expiration(new Date(System.currentTimeMillis() + REFRESH_TOKEN_EXP))
                .signWith(key)
                .compact();
    }

    // ================= PARSE =================

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
//Nhóm hàm EXTRACT (đọc dữ liệu từ token)
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Long extractUserId(String token) {
        return extractAllClaims(token).get("userId", Long.class);
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    @SuppressWarnings("unchecked")
    public List<String> extractPermissions(String token) {
        return extractAllClaims(token).get("permissions", List.class);
    }

    public Long extractTenantId(String token) {
        return extractAllClaims(token).get("tenantId", Long.class);
    }

    public Long extractBranchId(String token) {
        return extractAllClaims(token).get("branchId", Long.class);
    }

    public String extractJti(String token) {
        return extractAllClaims(token).getId();
    }

    // ================= VALIDATE =================

    public boolean isTokenValid(String token) {
        try {
            Claims claims = extractAllClaims(token);
            return !isExpired(claims);
        } catch (Exception e) {
            return false;
        }
    }
    //Check token hết hạn chưa
    private boolean isExpired(Claims claims) {
        return claims.getExpiration().before(new Date());
    }

    // ================= UTIL =================

    public long getRemainingTime(String token) {
        Claims claims = extractAllClaims(token);
        return (claims.getExpiration().getTime() - System.currentTimeMillis()) / 1000;
    }
    //láy thong tin khong cân token

    public  String getCurrentUsername() {
        return SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
    }
    public  Long getCurrentTenantId() {
        UserPrincipal principal = (UserPrincipal) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        return principal.getTenantId();
    }

    public  Long getCurrentUserId() {
        UserPrincipal principal = (UserPrincipal) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        return principal.getUserId();
    }

    public Long getCurrentBranchId() {
        UserPrincipal principal = (UserPrincipal) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        return principal.getBranchId();
    }
}
