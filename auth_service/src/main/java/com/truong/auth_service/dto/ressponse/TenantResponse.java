package com.truong.auth_service.dto.ressponse;
import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class TenantResponse {
    private Long id;
    private String name;
    private String status;
}