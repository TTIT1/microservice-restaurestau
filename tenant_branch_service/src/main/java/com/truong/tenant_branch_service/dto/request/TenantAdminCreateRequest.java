package com.truong.tenant_branch_service.dto.request;

import java.time.LocalDateTime;

public record TenantAdminCreateRequest(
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
