package com.truong.tenant_branch_service.controller;

import com.truong.tenant_branch_service.dto.request.BranchCreateRequest;
import com.truong.tenant_branch_service.dto.request.BranchEmployeeCreateRequest;
import com.truong.tenant_branch_service.dto.request.BranchUpdateRequest;
import com.truong.tenant_branch_service.dto.response.BranchEmployeeResponse;
import com.truong.tenant_branch_service.dto.response.BranchResponse;
import com.truong.tenant_branch_service.exception.ApiResponse;
import com.truong.tenant_branch_service.exception.ErrorCode;
import com.truong.tenant_branch_service.service.BranchService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/branch")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class BranchController {

    BranchService branchService;

    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('MANAGER') or hasAuthority('branch.manage')")
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<BranchResponse>> createBranch(@Valid @RequestBody BranchCreateRequest request) {
        return success(branchService.createBranch(request));
    }

    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('MANAGER') or hasAuthority('branch.manage')")
    @PostMapping("/get/all/branch")
    public ResponseEntity<ApiResponse<List<BranchResponse>>> getAllBranches() {
        return success(branchService.getAllBranches());
    }

    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('MANAGER') or hasAuthority('branch.manage')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BranchResponse>> getBranchById(@PathVariable Long id) {
        return success(branchService.getBranchById(id));
    }

    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('MANAGER') or hasAuthority('branch.manage')")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BranchResponse>> updateBranch(
            @PathVariable Long id,
            @Valid @RequestBody BranchUpdateRequest request
    ) {
        return success(branchService.updateBranch(id, request));
    }

    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('MANAGER') or hasAuthority('branch.manage')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBranch(@PathVariable Long id) {
        branchService.deleteBranch(id);
        return success(null);
    }
//
//    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('MANAGER') or hasAuthority('user.manage')")
//    @PostMapping("/{id}/employee")
//    public ResponseEntity<ApiResponse<BranchEmployeeResponse>> addEmployeeToBranch(
//            @PathVariable Long id,
//            @Valid @RequestBody BranchEmployeeCreateRequest request
//    ) {
//        return success(branchService.addEmployeeToBranch(id, request));
//    }

    private <T> ResponseEntity<ApiResponse<T>> success(T result) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setResult(result);
        response.setCode(ErrorCode.SUCCESS.getCode());
        response.setMessages(ErrorCode.SUCCESS.getMessage());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
