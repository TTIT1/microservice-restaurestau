package com.truong.tenant_branch_service.exception;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter

public enum ErrorCode {

    SUCCESS(1000, "Success", HttpStatus.OK),
    MENU_ITEM_NOT_FOUND(6003, "MENU_ITEM_NOT_FOUND", HttpStatus.NOT_FOUND),
    USER_EXISTS(3001, "User already exists", HttpStatus.CONFLICT),
    USER_NOT_FOUND(3002, "User not found", HttpStatus.NOT_FOUND),
    DUPLICATE_RECORD(3003, "Duplicate record", HttpStatus.CONFLICT),
    ROLE_NOT_FOUND(6003, "ROLE_NOT_FOUND", HttpStatus.NOT_FOUND),
    INVALID_CREDENTIALS(3004, "Invalid username or password", HttpStatus.UNAUTHORIZED),

    TENAN_NOT_FOUND(5003, "Tenant not found", HttpStatus.NOT_FOUND),
    BRANCH_NOT_FOUND(5004, "Branch not found", HttpStatus.NOT_FOUND),

    IMAGE_INVALID_TYPE(6010, "Invalid image type. Allowed: jpeg, png, webp", HttpStatus.BAD_REQUEST),
    IMAGE_TOO_LARGE(6011, "Image file exceeds the 5 MB limit", HttpStatus.BAD_REQUEST),
    IMAGE_UPLOAD_FAILED(6012, "Failed to store image file", HttpStatus.INTERNAL_SERVER_ERROR),

    COMBO_NOT_FOUND(7001, "Combo not found", HttpStatus.NOT_FOUND),
    COMBO_ITEM_NOT_FOUND(7002, "ComboItem not found", HttpStatus.NOT_FOUND),
    COMBO_ITEM_DUPLICATE(7003, "This menu item already exists in the combo", HttpStatus.CONFLICT),

    // Inventory errors (8xxx)
    INGREDIENT_NOT_FOUND(8001, "Ingredient not found", HttpStatus.NOT_FOUND),
    RECIPE_NOT_FOUND(8002, "Recipe not found", HttpStatus.NOT_FOUND),
    RECIPE_DUPLICATE(8003, "Recipe already exists for this menu item and ingredient", HttpStatus.CONFLICT),
    INVENTORY_NOT_FOUND(8004, "Inventory record not found", HttpStatus.NOT_FOUND),
    INVALID_TRANSACTION_TYPE(8005, "Invalid transaction type. Allowed: IMPORT, EXPORT, ADJUST", HttpStatus.BAD_REQUEST),

    // Order errors (9xxx)
    ORDER_NOT_FOUND(9001, "Order not found", HttpStatus.NOT_FOUND),
    ORDER_ITEM_NOT_FOUND(9002, "Order item not found", HttpStatus.NOT_FOUND),
    INVALID_ORDER_STATUS(9003, "Invalid order status transition", HttpStatus.BAD_REQUEST),
    ORDER_ALREADY_PAID(9004, "Order has already been paid", HttpStatus.CONFLICT),
    KITCHEN_TICKET_NOT_FOUND(9005, "Kitchen ticket not found", HttpStatus.NOT_FOUND),
    PAYMENT_NOT_FOUND(9006, "Payment not found", HttpStatus.NOT_FOUND),
    INVALID_ORDER_ITEM(9007, "Either menuItemId or comboId is required", HttpStatus.BAD_REQUEST),
    TABLE_ALREADY_HAS_ACTIVE_ORDER(9008, "Table already has an active order", HttpStatus.CONFLICT),

    // Table & Customer errors (10xxx)
    TABLE_NOT_FOUND(10001, "Restaurant table not found", HttpStatus.NOT_FOUND),
    TABLE_CODE_DUPLICATE(10002, "Table code already exists in this branch", HttpStatus.CONFLICT),
    TABLE_HAS_ACTIVE_ORDER(10003, "Cannot delete table with active orders", HttpStatus.CONFLICT),
    TABLE_GROUP_NOT_FOUND(10004, "Table group not found", HttpStatus.NOT_FOUND),
    RESERVATION_NOT_FOUND(10005, "Reservation not found", HttpStatus.NOT_FOUND),
    RESERVATION_TIME_CONFLICT(10006, "Table already reserved for this time period", HttpStatus.CONFLICT),
    RESERVATION_ALREADY_COMPLETED(10007, "Reservation already completed or cancelled", HttpStatus.CONFLICT),
    CUSTOMER_NOT_FOUND(10008, "Customer not found", HttpStatus.NOT_FOUND),
    INVALID_TABLE_STATUS(10009, "Invalid table status", HttpStatus.BAD_REQUEST),

    // Guest Session errors (11xxx)
    GUEST_TABLE_TOKEN_NOT_FOUND(11001, "Table token not found", HttpStatus.NOT_FOUND),
    GUEST_TABLE_UNAVAILABLE(11002, "Table is unavailable", HttpStatus.CONFLICT),
    GUEST_SESSION_INVALID(11010, "Guest session invalid", HttpStatus.UNAUTHORIZED),
    GUEST_SESSION_EXPIRED(11011, "Guest session expired", HttpStatus.UNAUTHORIZED),
    GUEST_ACTIVE_ORDER_NOT_FOUND(11012, "Active order not found", HttpStatus.NOT_FOUND),
    GUEST_INVALID_ORDER_ITEM(11013, "Invalid guest order item", HttpStatus.BAD_REQUEST),
    // Operations errors (11xxx)
    SHIFT_NOT_FOUND(11001, "Shift not found", HttpStatus.NOT_FOUND),
    SHIFT_ALREADY_OPEN(11002, "A shift is already open for this branch", HttpStatus.CONFLICT),
    NO_OPEN_SHIFT(11003, "No open shift found", HttpStatus.NOT_FOUND),
    PROMOTION_NOT_FOUND(11004, "Promotion not found", HttpStatus.NOT_FOUND),
    PROMOTION_CODE_DUPLICATE(11005, "Promotion code already exists", HttpStatus.CONFLICT),
    PROMOTION_EXPIRED(11006, "Promotion has expired or not yet started", HttpStatus.BAD_REQUEST),
    PROMOTION_USAGE_LIMIT_REACHED(11007, "Promotion usage limit reached", HttpStatus.BAD_REQUEST),
    PROMOTION_MIN_ORDER_NOT_MET(11008, "Order value does not meet minimum requirement", HttpStatus.BAD_REQUEST),
    PROMOTION_INACTIVE(11009, "Promotion is not active", HttpStatus.BAD_REQUEST),
    PROMOTION_CUSTOMER_LIMIT_REACHED(11010, "Customer has reached usage limit for this promotion", HttpStatus.BAD_REQUEST),

    NOT_FOUND_SESSION(4004, "id ko ton tai", HttpStatus.NOT_FOUND),

    INTERNAL_ERROR(4001, "Internal server error {min}", HttpStatus.INTERNAL_SERVER_ERROR);

    final int code;
    final String message;
    final HttpStatusCode httpStatusCode;

    ErrorCode(int code, String message, HttpStatusCode httpStatusCode) {
        this.code = code;
        this.message = message;
        this.httpStatusCode = httpStatusCode;
    }

}
