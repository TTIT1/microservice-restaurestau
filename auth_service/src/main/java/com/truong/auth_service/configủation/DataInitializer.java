package com.truong.auth_service.configủation;

import com.truong.auth_service.enums.PermissionEnum;
import com.truong.auth_service.model.Permission;
import com.truong.auth_service.model.Role;
import com.truong.auth_service.model.User;
import com.truong.auth_service.respository.PermissionRepository;
import com.truong.auth_service.respository.RoleRepository;
import com.truong.auth_service.respository.UserRepository;
import com.truong.auth_service.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;

    @Bean
    CommandLineRunner init() {
        return args -> {
            syncPermissions();
            roleService.syncRoles();
            createSystemAdmin();
        };
    }

    private void syncPermissions() {
        for (PermissionEnum permissionEnum : PermissionEnum.values()) {
            permissionRepository.findByCode(permissionEnum.getCode())
                    .orElseGet(() -> permissionRepository.save(
                            Permission.builder()
                                    .code(permissionEnum.getCode())
                                    .name(permissionEnum.name())
                                    .groupName(permissionEnum.getGroup())
                                    .description(permissionEnum.getLabel())
                                    .build()
                    ));
        }
    }

    private void createSystemAdmin() {
        String email = "system@admin.com";

        if (userRepository.findByEmail(email).isPresent()) {
            return;
        }

        Role role = roleRepository.findByName("SYSTEM_ADMIN")
                .orElseThrow();

        User user = User.builder()
                .username("system")
                .email(email)
                .fullName("Nguyen The Truong")
                .password(passwordEncoder.encode("123456"))
                .role(role)
                .tenantId(null)
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);
    }
}
