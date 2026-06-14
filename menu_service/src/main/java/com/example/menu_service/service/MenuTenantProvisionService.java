package com.example.menu_service.service;

public interface MenuTenantProvisionService {
    void provisionTenant(String schemaName);

    private void validateSchemaName(String schemaName) {}
}
