package com.truong.tenant_branch_service.service.Impl;



import com.truong.tenant_branch_service.dto.menu_service.request.TenantProvisionRequest;
import com.truong.tenant_branch_service.dto.request.TenantAdminCreateRequest;
import com.truong.tenant_branch_service.dto.request.TenantCreateRequest;
import com.truong.tenant_branch_service.dto.response.GetTenantResponse;
import com.truong.tenant_branch_service.dto.response.TenantAdminCreateResponse;
import com.truong.tenant_branch_service.dto.response.TenantCreateResponse;
import com.truong.tenant_branch_service.dto.response.TenantResponse;
import com.truong.tenant_branch_service.enums.TenantPlan;
import com.truong.tenant_branch_service.enums.TenantStatus;
import com.truong.tenant_branch_service.exception.ApiResponse;
import com.truong.tenant_branch_service.exception.AppExcepotion;
import com.truong.tenant_branch_service.exception.ErrorCode;
import com.truong.tenant_branch_service.mapper.TenantMapper;
import com.truong.tenant_branch_service.model.Tenant;
import com.truong.tenant_branch_service.repository.TenantRepository;
import com.truong.tenant_branch_service.repository.httpclient.AuthServiceClient;
import com.truong.tenant_branch_service.repository.httpclient.MenuServiceClient;
import com.truong.tenant_branch_service.service.TenantService;
import com.truong.tenant_branch_service.service.TenantSchemaService;
import feign.FeignException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RequiredArgsConstructor

public class TenantServiceImlp implements TenantService {

   final TenantRepository tenantRepository;
   final AuthServiceClient authServiceClient;
   final TenantSchemaService tenantSchemaService;
   final MenuServiceClient menuServiceClient;

    @Override
    @Transactional
    public TenantCreateResponse createTenant(TenantCreateRequest request) {

        if (tenantRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new AppExcepotion(ErrorCode.USER_EXISTS);
        }

        Tenant tenant = TenantMapper.toEntity(request);
        tenant.setPlan(TenantPlan.BASIC.name());
        tenant.setStatus(TenantStatus.TRIAL.name());
        tenant.setCreatedAt(LocalDateTime.now());
        tenant.setUpdatedAt(LocalDateTime.now());

        tenant = tenantRepository.saveAndFlush(tenant);
        tenant.setSchemaName(tenantSchemaService.buildSchemaName(tenant.getId()));
        tenant = tenantRepository.saveAndFlush(tenant);
        tenantSchemaService.provisionTenantSchema(tenant);


        try {
            ApiResponse<TenantAdminCreateResponse> response =
                    authServiceClient.createTenantAdmin(buildTenantAdminRequest(tenant));
            TenantAdminCreateResponse admin = response.getResult();

            if (admin.id() != null) {
                tenant.setUserId(admin.id());
            } else {
                log.warn("admin.id() is NULL! Check Feign response mapping");
                tenant.setStatus(TenantStatus.ACTIVE.name());
            }

        } catch (FeignException e) {
            log.error("Feign error khi tạo admin: {}", e.getMessage());
            tenant.setStatus(TenantStatus.ACTIVE.name());
        }
        try {
            ApiResponse<Void> response = menuServiceClient.provisionTenant(TenantProvisionRequest.builder()
                    .tenantId(tenant.getId())
                            .schemaName(tenant.getSchemaName())
                    .build());
        } catch (FeignException e) {
            log.error("Feign error khi tạo admin: {}", e.getMessage());
            tenant.setStatus(TenantStatus.ACTIVE.name());
        }

        tenant.setUpdatedAt(LocalDateTime.now());
        tenant = tenantRepository.saveAndFlush(tenant);

        return TenantCreateResponse.builder()
                .id(tenant.getId())
                .email(tenant.getEmail())
                .name(tenant.getName())
                .phone(tenant.getPhone())
                .schemaName(tenant.getSchemaName())
                .status(tenant.getStatus())
                .plan(tenant.getPlan())
                .createdAt(tenant.getCreatedAt())
                .build();
    }

    private TenantAdminCreateRequest buildTenantAdminRequest(Tenant tenant) {
        return new TenantAdminCreateRequest(
                tenant.getEmail(),
                tenant.getEmail(),
                "Cong ty co phan " + tenant.getName(),
                "123456",
                tenant.getPhone(),
                "SUPER_ADMIN",
                tenant.getId(),
                "ACTIVE",
                tenant.getCreatedAt()
        );
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }

   
    @Override
    public List<GetTenantResponse> GET_TENANT_RESPONSE_LIST() {

        List<GetTenantResponse> getTenantResponses = TenantMapper.toResponse(tenantRepository.findAll());
          return getTenantResponses;

    }

    @Override
    public TenantResponse updateTenantStatus(String email, String status) {
         

           Tenant tenant = tenantRepository.findByEmail(email)
                   .orElseThrow(() -> new AppExcepotion(ErrorCode.TENAN_NOT_FOUND));
           tenant.setStatus(status);
           tenant.setUpdatedAt(LocalDateTime.now());
           tenant = tenantRepository.saveAndFlush(tenant);
           authServiceClient.updateUserStatus(tenant.getEmail(), status);
              return TenantResponse.builder()
                     .id(tenant.getId())
                     .name(tenant.getName())
                     .status(tenant.getStatus())
                     .build();
    }

}
