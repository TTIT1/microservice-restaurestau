package com.truong.tenant_branch_service.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TenantCreateResponse {

    private Long id;

    private String name;
    private String email;
    private String phone;
    private String schemaName;

    private String status; // TRIAL mặc định
    private String plan; // BASIC mặc định

    private LocalDateTime createdAt;
}
