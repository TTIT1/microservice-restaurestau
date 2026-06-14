package com.truong.auth_service.enums;

import java.util.Arrays;

public enum PermissionEnum {
    TENANT_MANAGE("tenant.manage", "TENANT", "Quan ly tenant"),
    BRANCH_MANAGE("branch.manage", "BRANCH", "Quan ly branch"),
    BRANCH_VIEW("branch.view", "BRANCH", "Xem branch"),
    USER_MANAGE("user.manage", "USER", "Quan ly nhan vien"),
    ROLE_MANAGE("role.manage", "RBAC", "Quan ly role"),
    MENU_MANAGE("menu.manage", "MENU", "Quan ly menu"),
    MENU_VIEW("menu.view", "MENU", "Xem menu"),
    ORDER_CREATE("order.create", "ORDER", "Tao order"),
    ORDER_VIEW("order.view", "ORDER", "Xem order"),
    ORDER_UPDATE("order.update", "ORDER", "Cap nhat order"),
    ORDER_MANAGE("order.manage", "ORDER", "Quan ly order"),
    PAYMENT_CREATE("payment.create", "PAYMENT", "Tao payment"),
    PAYMENT_VIEW("payment.view", "PAYMENT", "Xem payment"),
    PAYMENT_MANAGE("payment.manage", "PAYMENT", "Quan ly payment"),
    INVENTORY_VIEW("inventory.view", "INVENTORY", "Xem kho"),
    INVENTORY_MANAGE("inventory.manage", "INVENTORY", "Quan ly kho"),
    REPORT_VIEW("report.view", "REPORT", "Xem bao cao"),
    REPORT_EXPORT("report.export", "REPORT", "Xuat bao cao"),
    SHIFT_OPEN("shift.open", "SHIFT", "Mo ca"),
    SHIFT_CLOSE("shift.close", "SHIFT", "Dong ca"),
    SHIFT_MANAGE("shift.manage", "SHIFT", "Quan ly ca"),
    TABLE_MANAGE("table.manage", "TABLE", "Quan ly ban"),
    CUSTOMER_VIEW("customer.view", "CUSTOMER", "Xem khach"),
    KITCHEN_VIEW("kitchen.view", "KITCHEN", "Xem KDS"),
    KITCHEN_UPDATE("kitchen.update", "KITCHEN", "Cap nhat KDS"),
    PROMOTION_APPLY("promotion.apply", "PROMO", "Ap dung KM"),
    PROMOTION_MANAGE("promotion.manage", "PROMO", "Quan ly KM"),
    CAMERA_VIEW("camera.view", "CAMERA", "Xem camera chi nhanh");

    private final String code;
    private final String group;
    private final String label;

    PermissionEnum(String code, String group, String label) {
        this.code = code;
        this.group = group;
        this.label = label;
    }

    public String getCode() {
        return code;
    }

    public String getGroup() {
        return group;
    }

    public String getLabel() {
        return label;
    }

    public static PermissionEnum fromCode(String code) {
        return Arrays.stream(values())
                .filter(permission -> permission.code.equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown permission code: " + code));
    }
}
