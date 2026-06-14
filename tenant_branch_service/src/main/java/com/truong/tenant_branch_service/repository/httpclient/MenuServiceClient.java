package com.truong.tenant_branch_service.repository.httpclient;


import com.truong.tenant_branch_service.dto.menu_service.request.TenantProvisionRequest;
import com.truong.tenant_branch_service.exception.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "menu-service", url = "${services.menu.url:http://localhost:8083}")
public interface MenuServiceClient {
    @PostMapping("/internal/tenants/provision")
    ApiResponse<Void>provisionTenant(@RequestBody TenantProvisionRequest request);

}
