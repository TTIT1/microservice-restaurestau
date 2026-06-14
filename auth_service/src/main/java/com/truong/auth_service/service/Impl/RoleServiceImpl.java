package com.truong.auth_service.service.Impl;

import com.truong.auth_service.enums.PermissionEnum;
import com.truong.auth_service.enums.RoleEnum;
import com.truong.auth_service.model.Permission;
import com.truong.auth_service.model.Role;
import com.truong.auth_service.model.RolePermission;
import com.truong.auth_service.model.id.RolePermissionId;
import com.truong.auth_service.respository.PermissionRepository;
import com.truong.auth_service.respository.RoleRepository;
import com.truong.auth_service.service.RoleService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;


    @Override
    @Transactional
    public void syncRoles() {

        for (RoleEnum r : RoleEnum.values()) {
            Role role = roleRepository.findByName(r.name())
                    .orElseGet(() -> roleRepository.save(
                            Role.builder()
                                    .name(r.name())
                                    .description(r.getDescription())
                                    .isSystem(r == RoleEnum.SYSTEM_ADMIN)
                                    .build()
                    ));

            Set<String> expectedCodes = r.getDefaultPermissions().stream()
                    .map(PermissionEnum::getCode)
                    .collect(java.util.stream.Collectors.toSet());

            role.getRolePermissions().removeIf(rp -> !expectedCodes.contains(rp.getPermission().getCode()));

            Set<String> existingCodes = role.getRolePermissions().stream()
                    .map(rp -> rp.getPermission().getCode())
                    .collect(java.util.stream.Collectors.toSet());

            for (PermissionEnum p : r.getDefaultPermissions()) {
                if (!existingCodes.contains(p.getCode())) {
                    Permission permission = permissionRepository.findByCode(p.getCode())
                            .orElseThrow();

                    RolePermission rp = new RolePermission();
                    rp.setId(new RolePermissionId(role.getId(), permission.getId()));
                    rp.setRole(role);
                    rp.setPermission(permission);

                    role.getRolePermissions().add(rp);
                }
            }

            roleRepository.save(role);
        }
    }
}
