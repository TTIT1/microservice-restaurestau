package com.truong.tenant_branch_service.service;


import com.truong.tenant_branch_service.dto.request.TenantCreateRequest;
import com.truong.tenant_branch_service.dto.response.GetTenantResponse;
import com.truong.tenant_branch_service.dto.response.TenantCreateResponse;
import com.truong.tenant_branch_service.dto.response.TenantResponse;

import java.util.List;

public interface TenantService {
    TenantCreateResponse createTenant(TenantCreateRequest request);
    // TenantResponse suspendTenant(Long tenantId);// khóa
    // TenantResponse activateTenant(Long tenantId);//mở khóakhóa
    List<GetTenantResponse> GET_TENANT_RESPONSE_LIST();
    TenantResponse updateTenantStatus(String email, String status);

}
