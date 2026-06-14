package com.truong.tenant_branch_service.dto.response;

import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record BranchResponse(
        Long id,
        Long tenantId,
        String tenantName,
        String name,
        String address,
        String phone,
        String timezone,
        String status,
        LocalDateTime createdAt
) {}