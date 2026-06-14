package com.truong.tenant_branch_service.dto.response;

import java.time.LocalDateTime;

public record TenantAdminCreateResponse(
         Long id,

         String name,
         String email,
         String phone,

         String status,
         String plan ,

         LocalDateTime createdAt
) {
}
