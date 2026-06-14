package com.truong.tenant_branch_service.controller;

import ch.qos.logback.core.model.processor.PhaseIndicator;
import com.truong.tenant_branch_service.dto.request.TenantCreateRequest;
import com.truong.tenant_branch_service.dto.response.GetTenantResponse;
import com.truong.tenant_branch_service.dto.response.TenantCreateResponse;
import com.truong.tenant_branch_service.dto.response.TenantResponse;
import com.truong.tenant_branch_service.exception.ApiResponse;
import com.truong.tenant_branch_service.exception.ErrorCode;
import com.truong.tenant_branch_service.service.TenantService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/tenant")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class TenantController {

    TenantService tenantService;

    @PreAuthorize("hasRole('SUPER_ADMIN') or hasAuthority('tenant.manage')")
    @PostMapping("/get/all/tenant")
    public ResponseEntity<ApiResponse<List<GetTenantResponse>>> getAllTenant() {
        return success(tenantService.GET_TENANT_RESPONSE_LIST());
    }

    @PreAuthorize("hasRole('SYSTEM_ADMIN') or hasAuthority('tenant.manage')")
    @PostMapping("/creat")
    public ResponseEntity<ApiResponse<TenantCreateResponse>> createTenant(@Valid @RequestBody TenantCreateRequest request) {
        return success(tenantService.createTenant(request));
    }

    @PreAuthorize("hasRole('SYSTEM_ADMIN') or hasAuthority('tenant.manage')")
    @PatchMapping("/update/{id}/{status}")
    public ResponseEntity<ApiResponse<TenantResponse>> updateStatus( @Valid @RequestParam("email") String email,
                                                                     @RequestParam("status") String statusf)
    {
        return success(tenantService.updateTenantStatus(email,statusf));
    }

    private <T> ResponseEntity<ApiResponse<T>> success(T result) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setResult(result);
        response.setCode(ErrorCode.SUCCESS.getCode());
        response.setMessages(ErrorCode.SUCCESS.getMessage());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
