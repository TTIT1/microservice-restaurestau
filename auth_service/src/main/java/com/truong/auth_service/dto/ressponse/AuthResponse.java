package com.truong.auth_service.dto.ressponse;


public record AuthResponse(String token, String refreshToken) { }