package com.truong.auth_service.controller;



import com.truong.auth_service.dto.request.BranchUserCreateRequest;
import com.truong.auth_service.dto.request.TenantUserRequest;
import com.truong.auth_service.dto.ressponse.BranchEmployeeResponse;
import com.truong.auth_service.dto.ressponse.TenantResponse;
import com.truong.auth_service.dto.ressponse.TenantUserCreateResponse;
import com.truong.auth_service.exception.ApiResponse;
import com.truong.auth_service.exception.ErrorCode;
import com.truong.auth_service.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Tag(name = "1. Users", description = "API tao user cho tenant")
@RestController
@RequestMapping("/internal/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Value("${services.internal-token:${AUTH_INTERNAL_TOKEN:dev-internal-token}}")
    private String internalToken;

    @PostMapping("/tenant-admin")
    public ResponseEntity< ApiResponse<TenantUserCreateResponse>> createTenantUser(
            @RequestHeader(value = "X-Internal-Token", required = false) String requestInternalToken,
            @RequestBody TenantUserRequest request
    ) {
        validateInternalToken(requestInternalToken);
        return success(userService.createTenantUser(request));
    }
    // ← THÊM ENDPOINT NÀY
    @PostMapping("/branch-employee")
    public ResponseEntity<ApiResponse< BranchEmployeeResponse>> createBranchEmployee(
            @RequestHeader(value = "X-Internal-Token", required = false) String requestInternalToken,
            @RequestBody BranchUserCreateRequest request) {
        validateInternalToken(requestInternalToken);
        return success( userService.createBranchEmployee(request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<TenantResponse>> updateUserStatus(
            @RequestHeader(value = "X-Internal-Token", required = false) String requestInternalToken,
            @RequestParam String email,
            @RequestParam String status
    ) {
        validateInternalToken(requestInternalToken);
        return success(userService.updateStatus(email, status));
    }

    private void validateInternalToken(String requestInternalToken) {
        if (!internalToken.equals(requestInternalToken)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Invalid internal token");
        }
    }
    private <T> ResponseEntity<ApiResponse<T>> success(T result) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setResult(result);
        response.setCode(ErrorCode.SUCCESS.getCode());
        response.setMessages(ErrorCode.SUCCESS.getMessage());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
