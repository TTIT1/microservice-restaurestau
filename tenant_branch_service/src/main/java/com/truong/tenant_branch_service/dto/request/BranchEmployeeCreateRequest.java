package com.truong.tenant_branch_service.dto.request;

import jakarta.validation.constraints.NotBlank;

public record BranchEmployeeCreateRequest(
    @NotBlank(message = "Username không được để trống") String username,
    @NotBlank(message = "Password không được để trống") String password,
    @NotBlank(message = "Họ tên không được để trống") String fullName,
    String phone,
    String email,
    @NotBlank(message = "Role không được để trống") String roleName
) {}
