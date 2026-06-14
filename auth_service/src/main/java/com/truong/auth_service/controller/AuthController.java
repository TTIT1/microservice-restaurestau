package com.truong.auth_service.controller;

import com.truong.auth_service.dto.request.AuthRequest;
import com.truong.auth_service.dto.ressponse.AuthResponse;
import com.truong.auth_service.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "0. Auth & Login", description = "Đăng nhập hệ thống. Trả về JWT Token. Cần truyền token dạng 'Bearer {token}' vào authorization header để gọi các API bảo mật.")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }

//    @PatchMapping("/ChangePassword")
//    public
//}
}