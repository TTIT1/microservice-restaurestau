package com.truong.auth_service.security;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class GuestPrincipal {

    String branchName;
    Long branchId;
    Long tableId;
    String tableName;
    String role;
}
