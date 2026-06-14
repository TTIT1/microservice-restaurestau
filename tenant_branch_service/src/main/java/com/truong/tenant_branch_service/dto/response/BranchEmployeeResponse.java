package com.truong.tenant_branch_service.dto.response;

import java.time.LocalDateTime;

public record BranchEmployeeResponse(
    Long id,
    String username,
    String fullName,
    String phone,
    String email,
    String roleName,
    String status,
    LocalDateTime createdAt
) {}
