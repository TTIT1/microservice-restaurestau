package com.truong.auth_service.mapper;

import com.truong.auth_service.dto.request.BranchUserCreateRequest;
import com.truong.auth_service.dto.request.TenantUserRequest;
import com.truong.auth_service.dto.ressponse.BranchEmployeeResponse;
import com.truong.auth_service.model.Role;
import com.truong.auth_service.model.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Component
public class UserBranchMapper {


    public User toUser(BranchUserCreateRequest request, Role role, String encodedPassword, LocalDateTime createdAt) {
        return User.builder()
                .username(request.username())
                .email(request.username() + "@branch.com")
                .fullName(request.fullName())
                .password(encodedPassword)
                .phone(request.phone())
                .role(role)
                .tenantId(request.tenantId())
                .status("ACTIVE")
                .createdAt(createdAt)
                .build();
    }

    public BranchEmployeeResponse toBranchUserCreateResponse(User user){
        return BranchEmployeeResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .phone(user.getPhone())
                .email(user.getEmail())
        .roleName(user.getRole().getName())
        .status(user.getStatus())

        . createdAt(user.getCreatedAt())

                .build();


    }
}
