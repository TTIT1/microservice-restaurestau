package com.truong.tenant_branch_service.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BranchCreateRequest(

        @NotNull(message = "tenantId không được để trống")
        Long tenantId,

        @NotBlank(message = "Tên chi nhánh không được để trống")
        String name,

        String address,

        String phone,

        @NotBlank(message = "Timezone không được để trống")
        String timezone,

        @NotBlank(message = "Status không được để trống")
        String status


) {}