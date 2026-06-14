package com.truong.auth_service.enums;

import java.util.Set;

public enum RoleEnum {
    SYSTEM_ADMIN(
            "System Admin",
            "Quan ly toan bo he thong SaaS",
            Set.of(
                    PermissionEnum.TENANT_MANAGE
            )
    ),
    SUPER_ADMIN(
            "Tenant Admin",
            "Chu tenant - toan quyen trong tenant",
            allPermissions()
    ),
    MANAGER(
            "Manager",
            "Quan ly chi nhanh",
            Set.of(
                    PermissionEnum.BRANCH_VIEW,
                    PermissionEnum.USER_MANAGE,
                    PermissionEnum.REPORT_VIEW,
                    PermissionEnum.REPORT_EXPORT,
                    PermissionEnum.MENU_MANAGE,
                    PermissionEnum.ORDER_MANAGE,
                    PermissionEnum.PAYMENT_MANAGE,
                    PermissionEnum.INVENTORY_MANAGE,
                    PermissionEnum.CAMERA_VIEW,
                    PermissionEnum.SHIFT_MANAGE
            )
    ),
    CASHIER(
            "Cashier",
            "Thu ngan",
            Set.of(
                    PermissionEnum.ORDER_VIEW,
                    PermissionEnum.ORDER_UPDATE,
                    PermissionEnum.PAYMENT_CREATE,
                    PermissionEnum.PAYMENT_VIEW,
                    PermissionEnum.SHIFT_OPEN,
                    PermissionEnum.SHIFT_CLOSE,
                    PermissionEnum.PROMOTION_APPLY
            )
    ),
    WAITER(
            "Waiter",
            "Phuc vu ban",
            Set.of(
                    PermissionEnum.ORDER_CREATE,
                    PermissionEnum.ORDER_UPDATE,
                    PermissionEnum.ORDER_VIEW,
                    PermissionEnum.TABLE_MANAGE,
                    PermissionEnum.MENU_VIEW,
                    PermissionEnum.CUSTOMER_VIEW
            )
    ),
    KITCHEN(
            "Kitchen",
            "Bep (KDS)",
            Set.of(
                    PermissionEnum.KITCHEN_VIEW,
                    PermissionEnum.KITCHEN_UPDATE,
                    PermissionEnum.ORDER_VIEW,
                    PermissionEnum.INVENTORY_VIEW
            )
    );

    private final String displayName;
    private final String description;
    private final Set<PermissionEnum> defaultPermissions;

    RoleEnum(String displayName, String description, Set<PermissionEnum> defaultPermissions) {
        this.displayName = displayName;
        this.description = description;
        this.defaultPermissions = defaultPermissions;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public Set<PermissionEnum> getDefaultPermissions() {
        return defaultPermissions;
    }

    private static Set<PermissionEnum> allPermissions() {
        return Set.of(PermissionEnum.values());
    }
}
