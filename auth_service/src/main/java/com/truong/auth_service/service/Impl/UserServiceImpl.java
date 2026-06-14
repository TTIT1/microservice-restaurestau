package com.truong.auth_service.service.Impl;


import com.truong.auth_service.dto.request.BranchUserCreateRequest;
import com.truong.auth_service.dto.request.TenantUserRequest;
import com.truong.auth_service.dto.ressponse.BranchEmployeeResponse;
import com.truong.auth_service.dto.ressponse.TenantResponse;
import com.truong.auth_service.dto.ressponse.TenantUserCreateResponse;
import com.truong.auth_service.exception.AppExcepotion;
import com.truong.auth_service.exception.ErrorCode;
import com.truong.auth_service.mapper.UserBranchMapper;
import com.truong.auth_service.mapper.UserMapper;
import com.truong.auth_service.model.Role;
import com.truong.auth_service.model.User;
import com.truong.auth_service.model.UserBranch;
import com.truong.auth_service.respository.RoleRepository;
import com.truong.auth_service.respository.UserBranchRepository;
import com.truong.auth_service.respository.UserRepository;
import com.truong.auth_service.security.JwtUtil;
import com.truong.auth_service.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceImpl implements UserService {

    UserRepository userRepository;
    RoleRepository roleRepository;
    UserMapper userMapper;
    BCryptPasswordEncoder bCryptPasswordEncoder;
    JwtUtil jwtUtil;
  UserBranchMapper userBranchMapper;
  UserBranchRepository userBranchRepository;

    @Override
    public TenantUserCreateResponse createTenantUser(TenantUserRequest tenantUserRequest) {
        userRepository.findByTenantIdAndUsername(tenantUserRequest.tenantId(), tenantUserRequest.username())
                .ifPresent(user -> {
                    throw new AppExcepotion(ErrorCode.USER_EXISTS);
                });

        userRepository.findByEmail(tenantUserRequest.email())
                .ifPresent(user -> {
                    throw new AppExcepotion(ErrorCode.USER_EXISTS);
                });

        Role role = roleRepository.findByName(tenantUserRequest.roleName())
                .orElseThrow(() -> new AppExcepotion(ErrorCode.ROLE_NOT_FOUND));

        LocalDateTime createdAt = tenantUserRequest.createdAt() != null
                ? tenantUserRequest.createdAt()
                : LocalDateTime.now();

        String encodedPassword = bCryptPasswordEncoder.encode(tenantUserRequest.password());

        User user = userMapper.toUser(tenantUserRequest, role, encodedPassword, createdAt);
        User savedUser = userRepository.save(user);


        return userMapper.toTenantUserCreateResponse(savedUser);
    }


    @Override
    public BranchEmployeeResponse createBranchEmployee(BranchUserCreateRequest branchUserCreateRequest) {
        userRepository.findByTenantIdAndUsername(branchUserCreateRequest.tenantId(), branchUserCreateRequest.username())
                .ifPresent(user -> {
                    throw new AppExcepotion(ErrorCode.USER_EXISTS);
                });

        userRepository.findByEmail(branchUserCreateRequest.email())
                .ifPresent(user -> {
                    throw new AppExcepotion(ErrorCode.USER_EXISTS);
                });

        Role role = roleRepository.findByName(branchUserCreateRequest.roleName())
                .orElseThrow(() -> new AppExcepotion(ErrorCode.ROLE_NOT_FOUND));

        LocalDateTime createdAt = branchUserCreateRequest.createdAt() != null
                ? branchUserCreateRequest.createdAt()
                : LocalDateTime.now();

        String encodedPassword = bCryptPasswordEncoder.encode(branchUserCreateRequest.password());

        User user = userBranchMapper.toUser(branchUserCreateRequest, role, encodedPassword, createdAt);
        User savedUser = userRepository.save(user);

        UserBranch userBranch  = UserBranch.builder().user(user).branchId(branchUserCreateRequest.branchId()).isDefault(true).build();
        userBranchRepository.save(userBranch);

        return userBranchMapper.toBranchUserCreateResponse(savedUser);

    }


    @Override
    public TenantResponse updateStatus(String email, String status) {
      User users = userRepository.findByEmail(email).orElseThrow(() -> new AppExcepotion(ErrorCode.USER_EXISTS));
      if (users == null ){
          throw new AppExcepotion(ErrorCode.USER_EXISTS);
      }

        userRepository.updateStatus(email, status);
        return TenantResponse.builder()
                .id(users.getId())
                .status(users.getStatus())
                .name(users.getFullName())
                .build();

    }



}
