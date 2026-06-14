package com.truong.tenant_branch_service.service;

import com.truong.tenant_branch_service.dto.request.BranchCreateRequest;
import com.truong.tenant_branch_service.dto.request.BranchEmployeeCreateRequest;
import com.truong.tenant_branch_service.dto.request.BranchUpdateRequest;
import com.truong.tenant_branch_service.dto.response.BranchEmployeeResponse;
import com.truong.tenant_branch_service.dto.response.BranchResponse;

import java.util.List;

public interface BranchService {
    BranchResponse createBranch(BranchCreateRequest request);

    BranchResponse getBranchById(Long id);

    BranchResponse updateBranch(Long id, BranchUpdateRequest request);

    void deleteBranch(Long id);

    List<BranchResponse> getAllBranches();

    //BranchEmployeeResponse addEmployeeToBranch(Long branchId, BranchEmployeeCreateRequest request);
}
