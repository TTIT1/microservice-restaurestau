package com.truong.auth_service.dto.request;

import java.time.LocalDateTime;

public record BranchUserCreateRequest(
                Long tenantId,
                Long branchId,
                String username,
                String password,
                String fullName,
                String phone,
                String email,
                String roleName,
                boolean defaultBranch,
                LocalDateTime createdAt) {
}
