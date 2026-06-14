package com.truong.auth_service.service.Impl;

import com.truong.auth_service.dto.request.AuthRequest;
import com.truong.auth_service.dto.request.ChangePasswordRequest;
import com.truong.auth_service.dto.ressponse.AuthResponse;
import com.truong.auth_service.enums.RoleEnum;
import com.truong.auth_service.exception.ApiResponse;
import com.truong.auth_service.exception.AppExcepotion;
import com.truong.auth_service.exception.ErrorCode;
import com.truong.auth_service.model.User;
import com.truong.auth_service.model.UserBranch;
import com.truong.auth_service.respository.UserBranchRepository;
import com.truong.auth_service.respository.UserRepository;
import com.truong.auth_service.security.JwtUtil;
import com.truong.auth_service.security.UserPrincipal;
import com.truong.auth_service.service.AuthService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    UserRepository userRepository;
    BCryptPasswordEncoder bCryptPasswordEncoder;
    JwtUtil jwtUtil;
    UserBranchRepository userBranchRepository;

    @Override
    public AuthResponse login(AuthRequest authRequest) {

        User user = userRepository.findByUsername(authRequest.username())
                .orElseThrow(() -> new AppExcepotion(ErrorCode.INVALID_CREDENTIALS));
        Long branchId = resolveBranchId(user);
        boolean check = bCryptPasswordEncoder.matches(
                authRequest.password(),
                user.getPassword()
        );
        if (!user.getStatus().equals("ACTIVE")){
            throw new AppExcepotion(ErrorCode.INVALID_CREDENTIALS);
        }

        if (!check) {
            throw new AppExcepotion(ErrorCode.INVALID_CREDENTIALS);
        }
      if (user.getUserBranches()!=null){

      }

        String token = jwtUtil.generateAccessToken(user,branchId);
        String refreshToken = jwtUtil.generateRefreshToken(user,branchId);

        return new AuthResponse(token, refreshToken);
    }

//    @Override
//    public ApiResponse<Boolean> ChangePassword(ChangePasswordRequest changePasswordRequest) {
//             Long tenantId = jwtUtil.getCurrentTenantId();
//             Long userId = jwtUtil.getCurrentUserId();
//        User user = userRepository.findByTenantIdAndUserId(tenantId,userId).orElseThrow(()
//        -> new AppExcepotion(ErrorCode.USER_EXISTS));
//
//
//    }


    private Long resolveBranchId(User user) {
        if (user.getRole() == null || user.getRole().getName() == null) {
            return null;
        }

        String roleName = user.getRole().getName();
        if (RoleEnum.SYSTEM_ADMIN.name().equals(roleName)) {
            return null;
        }

        return userBranchRepository.findFirstByUser_IdAndIsDefaultTrue(user.getId())
                .or(() -> userBranchRepository.findFirstByUser_IdOrderByIdAsc(user.getId()))
                .map(UserBranch::getBranchId)
                .orElse(null);
    }
}
