package com.truong.tenant_branch_service.dto.request;

import jakarta.validation.constraints.Size;

public record BranchUpdateRequest(

        @Size(min = 1, message = "Tên chi nhánh không được rỗng")
        String name,

        String address,

        String phone,

        @Size(min = 1, message = "Timezone không được rỗng")
        String timezone

) {}
