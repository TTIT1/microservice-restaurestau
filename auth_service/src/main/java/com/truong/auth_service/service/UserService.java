package com.truong.auth_service.service;

import java.util.List;

import com.truong.auth_service.dto.ressponse.TenantResponse;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties.Apiversion.Use;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.truong.auth_service.dto.request.BranchUserCreateRequest;
import com.truong.auth_service.dto.request.TenantUserRequest;
import com.truong.auth_service.dto.ressponse.BranchEmployeeResponse;
import com.truong.auth_service.dto.ressponse.TenantUserCreateResponse;
import com.truong.auth_service.model.User;

import feign.Param;
import jakarta.transaction.Transactional;

public interface UserService {
    TenantUserCreateResponse createTenantUser(TenantUserRequest tenantUserRequest);
    BranchEmployeeResponse createBranchEmployee (BranchUserCreateRequest branchUserCreateRequest);

    TenantResponse updateStatus(String id, String status);

    
}
