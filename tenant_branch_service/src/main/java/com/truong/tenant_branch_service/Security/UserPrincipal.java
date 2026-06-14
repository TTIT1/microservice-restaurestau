package com.truong.tenant_branch_service.Security;

public class UserPrincipal {
    private Long userId;
    private Long tenantId;
    private Long branchId;

    public UserPrincipal(Long userId, Long tenantId ,Long branchId) {
        this.userId = userId;
        this.tenantId = tenantId;
        this.branchId=branchId;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public Long getBranchId(){
        return branchId;
    }
}