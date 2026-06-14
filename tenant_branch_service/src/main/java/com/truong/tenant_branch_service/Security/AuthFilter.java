package com.truong.tenant_branch_service.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AuthFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // Đọc header từ Gateway thay vì verify JWT
        String userIdStr = request.getHeader("X-User-Id");
        String role = request.getHeader("X-User-Role");
        String tenantIdStr = request.getHeader("X-Tenant-Id");
        String branchIdStr = request.getHeader("X-Branch-Id");
        String permissionsStr = request.getHeader("X-Permissions");

        if (userIdStr != null) {
            Long userId = Long.parseLong(userIdStr);
            // ← Fix: kiểm tra rỗng trước khi parse
            Long tenantId = (tenantIdStr != null && !tenantIdStr.isEmpty())
                    ? Long.parseLong(tenantIdStr) : null;
            Long branchId = (branchIdStr != null && !branchIdStr.isEmpty())
                    ? Long.parseLong(branchIdStr) : null;

            List<GrantedAuthority> authorities = new ArrayList<>();
            String authorityRole = role != null && role.startsWith("ROLE_") ? role : "ROLE_" + role;
            authorities.add(new SimpleGrantedAuthority(authorityRole));

            // Parse permissions từ header
            if (permissionsStr != null) {
                Arrays.stream(permissionsStr.split(","))
                        .map(SimpleGrantedAuthority::new)
                        .forEach(authorities::add);
            }

            // Vẫn dùng UserPrincipal như cũ
            UserPrincipal principal = new UserPrincipal(userId, tenantId, branchId);
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(principal, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        filterChain.doFilter(request, response);
    }

    // Vẫn giữ method này để dùng trong service
    public Long getIdByUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrincipal principal = (UserPrincipal) auth.getPrincipal();
        return principal.getUserId();
    }
}