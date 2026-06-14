package com.truong.auth_service.respository;

import com.truong.auth_service.model.User;
import com.truong.auth_service.model.UserBranch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserBranchRepository extends JpaRepository<UserBranch, Long> {
    Optional<UserBranch> findFirstByUser_IdAndIsDefaultTrue(Long userId);
    boolean existsByUserIdAndBranchId(Long userId, Long branchId);
    Optional<UserBranch> findFirstByUser_IdOrderByIdAsc(Long userId);

    Optional<UserBranch> findByBranchIdAndUser_Username(Long branchId, String username);

}
