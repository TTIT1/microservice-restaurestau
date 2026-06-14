package com.truong.auth_service.mapper;

import com.truong.auth_service.dto.request.TenantUserRequest;
import com.truong.auth_service.dto.ressponse.TenantUserCreateResponse;
import com.truong.auth_service.model.Role;
import com.truong.auth_service.model.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserMapper {

    public User toUser(TenantUserRequest request, Role role, String encodedPassword, LocalDateTime createdAt) {
        return User.builder()
                .username(request.username())
                .email(request.email())
                .fullName(request.fullName())
                .password(encodedPassword)
                .phone(request.phone())
                .role(role)
                .tenantId(request.tenantId())
                .status(request.status())
                .createdAt(createdAt)
                .build();
    }

    public TenantUserCreateResponse toTenantUserCreateResponse(User user) {
        return TenantUserCreateResponse.builder()
                .id(user.getId())
                .name(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .status(user.getStatus())
                .plan("BASIC")
                .createdAt(user.getCreatedAt())
                .build();
    }
}
