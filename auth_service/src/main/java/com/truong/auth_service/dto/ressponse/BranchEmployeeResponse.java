package com.truong.auth_service.dto.ressponse;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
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
