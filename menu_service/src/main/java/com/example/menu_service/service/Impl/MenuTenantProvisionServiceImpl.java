package com.example.menu_service.service.Impl;

import com.example.menu_service.service.MenuTenantProvisionService;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MenuTenantProvisionServiceImpl implements MenuTenantProvisionService {
    private final DataSource dataSource;

    public void provisionTenant(String schemaName) {
        validateSchemaName(schemaName);

        Flyway.configure()
                .dataSource(dataSource)
                .schemas(schemaName)
                .defaultSchema(schemaName)
                .createSchemas(true)
                .locations("classpath:db/migration/tenant")
                .placeholders(Map.of("tenant_schema", schemaName))
                .load()
                .migrate();
    }

    private void validateSchemaName(String schemaName) {
        if (schemaName == null || !schemaName.matches("tenant_[0-9]+")) {
            throw new IllegalArgumentException("Invalid schema name: " + schemaName);
        }
    }


}
