package com.example.menu_service.dto.request;

public record TenantProvisionRequest(
        Long tenantId,
        String schemaName
) {}