package com.truong.tenant_branch_service.dto.menu_service.request;

import lombok.Builder;

@Builder
public record TenantProvisionRequest(
        Long tenantId,
        String schemaName
) {}