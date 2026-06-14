package com.truong.tenant_branch_service.repository.httpclient;

import com.truong.tenant_branch_service.dto.request.BranchUserCreateRequest;
import com.truong.tenant_branch_service.dto.request.TenantAdminCreateRequest;
import com.truong.tenant_branch_service.dto.response.BranchEmployeeResponse;
import com.truong.tenant_branch_service.dto.response.TenantAdminCreateResponse;
import com.truong.tenant_branch_service.dto.response.TenantResponse;
import com.truong.tenant_branch_service.exception.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "auth-service", url = "${services.auth.url:http://localhost:8081}")
public interface AuthServiceClient {

    @PostMapping("/internal/users/tenant-admin")
    ApiResponse<TenantAdminCreateResponse> createTenantAdmin(
            @RequestBody TenantAdminCreateRequest request
    );

    @PostMapping("/internal/users/branch-employee")
    BranchEmployeeResponse createBranchEmployee(

            @RequestBody BranchUserCreateRequest request
    );
   
        @PatchMapping("/internal/users/{id}/status")
        TenantResponse updateUserStatus(
               @Valid @PathVariable("id") String email,
                @RequestParam("status") String statusf
        );

}
