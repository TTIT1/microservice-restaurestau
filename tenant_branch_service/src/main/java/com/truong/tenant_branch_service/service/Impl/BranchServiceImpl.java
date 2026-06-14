package com.truong.tenant_branch_service.service.Impl;

import com.truong.tenant_branch_service.Security.SecurityUtils;
import com.truong.tenant_branch_service.dto.request.BranchCreateRequest;
import com.truong.tenant_branch_service.dto.request.BranchEmployeeCreateRequest;
import com.truong.tenant_branch_service.dto.request.BranchUpdateRequest;
import com.truong.tenant_branch_service.dto.request.BranchUserCreateRequest;
import com.truong.tenant_branch_service.dto.response.BranchEmployeeResponse;
import com.truong.tenant_branch_service.dto.response.BranchResponse;
import com.truong.tenant_branch_service.enums.BranchStatus;
import com.truong.tenant_branch_service.exception.AppExcepotion;
import com.truong.tenant_branch_service.exception.ErrorCode;
import com.truong.tenant_branch_service.mapper.BranchMapper;
import com.truong.tenant_branch_service.model.Branch;
import com.truong.tenant_branch_service.model.Tenant;
import com.truong.tenant_branch_service.repository.BranchRepository;
import com.truong.tenant_branch_service.repository.TenantRepository;
import com.truong.tenant_branch_service.repository.httpclient.AuthServiceClient;
import com.truong.tenant_branch_service.service.BranchService;
import com.truong.tenant_branch_service.service.TenantSchemaService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    final TenantRepository tenantRepository;
    final BranchRepository branchRepository;
    final AuthServiceClient authServiceClient;
    final  SecurityUtils securityUtils;
    final TenantSchemaService tenantSchemaService;

    @Override
    @Transactional
    public BranchResponse createBranch(BranchCreateRequest request) {
        Long tenantId = resolveTenantId(request.tenantId());
        Tenant tenant = findTenantAndEnsureSchema(tenantId);
        tenantSchemaService.useTenantSchema(tenant);

        Branch branch = Branch.builder()
                .tenant(tenant)
                .name(request.name())
                .address(request.address())
                .phone(request.phone())
                .timezone(hasText(request.timezone()) ? request.timezone() : "Asia/Ho_Chi_Minh")
                .status(BranchStatus.ACTIVE.name())
                .createdAt(LocalDateTime.now())
                .build();

        branch = branchRepository.saveAndFlush(branch);

        String username = buildManagerUsername(branch);
        authServiceClient.createBranchEmployee(

                new BranchUserCreateRequest(
                        tenant.getId(),
                        branch.getId(),
                        username,
                        "123456",
                        branch.getName() + " Manager",
                        branch.getPhone(),

                        username + "@branch.local",
                        "MANAGER",
                        true,
                        branch.getCreatedAt()
                )
        );

        return BranchMapper.toResponse(branch);
    }

    @Override
    @Transactional
    public List<BranchResponse> getAllBranches() {
        Long tenantId = SecurityUtils.currentTenantId();
        if (tenantId != null) {
            Tenant tenant = findTenantAndEnsureSchema(tenantId);
            tenantSchemaService.useTenantSchema(tenant);
            return BranchMapper.toResponse(branchRepository.findByTenantId(tenantId));
        }
        return BranchMapper.toResponse(branchRepository.findAll());
    }

    @Override
    @Transactional
    public BranchResponse getBranchById(Long id) {

        Long tenantId = securityUtils.currentTenantId();
        Tenant tenant = findTenantAndEnsureSchema(tenantId);
        tenantSchemaService.useTenantSchema(tenant);
        Branch branch = branchRepository.findByIdAndTenantId(id,tenantId);
        return BranchMapper.toResponse(branch);
    }

    @Override
    @Transactional
    public BranchResponse updateBranch(Long id, BranchUpdateRequest request) {
        Long tenantId = securityUtils.currentTenantId();
        Tenant tenant = findTenantAndEnsureSchema(tenantId);
        tenantSchemaService.useTenantSchema(tenant);
        Branch branch = branchRepository.findByIdAndTenantId(id,tenantId);

        if (request.name() != null) {
            branch.setName(request.name());
        }
        if (request.address() != null) {
            branch.setAddress(request.address());
        }
        if (request.phone() != null) {
            branch.setPhone(request.phone());
        }
        if (request.timezone() != null) {
            branch.setTimezone(request.timezone());
        }

        return BranchMapper.toResponse(branchRepository.save(branch));
    }

    @Override
    @Transactional
    public void deleteBranch(Long id) {
        Long tenantId = securityUtils.currentTenantId();
        Tenant tenant = findTenantAndEnsureSchema(tenantId);
        tenantSchemaService.useTenantSchema(tenant);
        Branch branch = branchRepository.findByIdAndTenantId(id,tenantId);
        branch.setStatus(BranchStatus.CLOSED.name());
        branchRepository.save(branch);
    }

//    @Override
//    @Transactional
//    public BranchEmployeeResponse addEmployeeToBranch(Long branchId, BranchEmployeeCreateRequest request) {
//        Branch branch = findBranchInCurrentTenant(branchId);
//
//        return authServiceClient.createBranchEmployee(
//                new BranchUserCreateRequest(
//                        branch.getTenant().getId(),
//                        branch.getId(),
//                        request.username(),
//                        request.password(),
//                        request.fullName(),
//                        request.phone(),
//                        request.email(),
//                        request.roleName(),
//                        true
//                )
//        );
//    }


    private Long resolveTenantId(Long requestTenantId) {
        Long tenantId = securityUtils.currentTenantId();
        if (tenantId != null) {
            return tenantId;
        }
        if (requestTenantId != null) {
            return requestTenantId;
        }
        throw new AppExcepotion(ErrorCode.TENAN_NOT_FOUND);
    }

    private Tenant findTenantAndEnsureSchema(Long tenantId) {
        if (tenantId == null) {
            throw new AppExcepotion(ErrorCode.TENAN_NOT_FOUND);
        }
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new AppExcepotion(ErrorCode.TENAN_NOT_FOUND));
        if (!hasText(tenant.getSchemaName())) {
            tenant.setSchemaName(tenantSchemaService.buildSchemaName(tenant.getId()));
            tenant = tenantRepository.saveAndFlush(tenant);
        }
        tenantSchemaService.provisionTenantSchema(tenant);
        return tenant;
    }

    private String buildManagerUsername(Branch branch) {
        String normalizedName = branch.getName()
                .replaceAll("\\s+", "")
                .toLowerCase();
        return normalizedName + "_manager_" + branch.getId();
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
