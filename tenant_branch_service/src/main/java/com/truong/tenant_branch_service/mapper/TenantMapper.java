package com.truong.tenant_branch_service.mapper;



import com.truong.tenant_branch_service.dto.request.TenantCreateRequest;
import com.truong.tenant_branch_service.dto.response.GetTenantResponse;
import com.truong.tenant_branch_service.model.Tenant;

import java.util.List;

public class TenantMapper {

    public static Tenant toEntity(TenantCreateRequest request) {
        return Tenant.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .build();
    }

    public static List<GetTenantResponse> toResponse(List<Tenant> tenants) {
        return tenants.stream()
                .map(tenant -> new GetTenantResponse(
                        tenant.getId(),
                        tenant.getName(),
                        tenant.getEmail(),
                        tenant.getPhone(),
                        tenant.getSchemaName(),
                        tenant.getStatus(),
                        tenant.getPlan(),
                        tenant.getBranches().size(),
                        tenant.getUserId(),
                        tenant.getCreatedAt(),
                        tenant.getUpdatedAt()
                ))
                .toList();
    }
}
