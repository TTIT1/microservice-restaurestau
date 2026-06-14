package com.truong.tenant_branch_service.dto.response;

import java.time.LocalDateTime;

public record GetTenantResponse(
        Long id,
        String name,
        String email,
        String phone,
        String schemaName,
        String status,
        String plan,
        int totalBranches,
        Long totalUsers,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
