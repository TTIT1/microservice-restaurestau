package com.truong.auth_service.service;


import com.truong.auth_service.dto.request.AuthRequest;
import com.truong.auth_service.dto.request.ChangePasswordRequest;
import com.truong.auth_service.dto.ressponse.AuthResponse;
import com.truong.auth_service.exception.ApiResponse;

public interface AuthService {
    AuthResponse login(AuthRequest authRequest);
    //ApiResponse<Boolean> ChangePassword(ChangePasswordRequest changePasswordRequest);

}
