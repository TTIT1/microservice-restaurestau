package com.truong.auth_service.dto.ressponse;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TenantUserCreateResponse {

    private Long id;

    private String name;
    private String email;
    private String phone;

    private String status; // TRIAL mặc định
    private String plan; // BASIC mặc định

    private LocalDateTime createdAt;
}