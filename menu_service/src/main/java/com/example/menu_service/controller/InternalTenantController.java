package com.example.menu_service.controller;

import com.example.menu_service.dto.request.TenantProvisionRequest;
import com.example.menu_service.service.MenuTenantProvisionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/internal/tenants")
@RequiredArgsConstructor
public class InternalTenantController {

    private final MenuTenantProvisionService provisionService;

    @Value("${services.internal-token:${AUTH_INTERNAL_TOKEN:dev-internal-token}}")
    private String internalToken;

    @PostMapping("/provision")
    public void provision(
            @RequestHeader(value = "X-Internal-Token", required = false) String requestInternalToken,
            @RequestBody TenantProvisionRequest request
    ) {
        if (!internalToken.equals(requestInternalToken)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Invalid internal token");
        }
        provisionService.provisionTenant(request.schemaName());
    }
}
