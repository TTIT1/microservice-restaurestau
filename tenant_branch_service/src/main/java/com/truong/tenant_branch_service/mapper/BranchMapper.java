package com.truong.tenant_branch_service.mapper;

import com.truong.tenant_branch_service.dto.response.BranchResponse;
import com.truong.tenant_branch_service.model.Branch;

import java.util.List;

public class BranchMapper {

    private BranchMapper() {
    }

    public static BranchResponse toResponse(Branch branch) {
        return BranchResponse.builder()
                .id(branch.getId())
                .tenantId(branch.getTenant().getId())
                .tenantName(branch.getTenant().getName())
                .name(branch.getName())
                .address(branch.getAddress())
                .phone(branch.getPhone())
                .timezone(branch.getTimezone())
                .status(branch.getStatus())
                .createdAt(branch.getCreatedAt())
                .build();
    }

    public static List<BranchResponse> toResponse(List<Branch> branches) {
        return branches.stream()
                .map(BranchMapper::toResponse)
                .toList();
    }
}
