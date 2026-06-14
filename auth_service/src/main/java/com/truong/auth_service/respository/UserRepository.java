package com.truong.auth_service.respository;

import com.truong.auth_service.model.User;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByTenantIdAndUsername(Long tenantId, String username);
//    Optional<User>findByTenantIdAndUserId(Long tenantId,Long userId);
//    Optional<User> findFirstByTenantIdOrderByIdAsc(Long tenantId);
  @Modifying
        @Transactional
    @Query("UPDATE User u SET u.status = :status WHERE u.email = :email")
    void updateStatus(@Param("id") String email,
                    @Param("status") String status);
                    
    User findByTenantId(Long id);
}
