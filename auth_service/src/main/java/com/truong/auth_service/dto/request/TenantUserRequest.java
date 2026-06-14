package com.truong.auth_service.dto.request;

import java.time.LocalDateTime;

public record TenantUserRequest(
        String username,
        String email,
        String fullName,
        String password,
        String phone,
        String roleName,
        Long tenantId,
        String status,
        LocalDateTime createdAt
) {
}
