package com.truong.tenant_branch_service.repository;


import com.truong.tenant_branch_service.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Long> {

    // Lấy tất cả branch theo tenantId
    List<Branch> findByTenantId(Long tenantId);

    // Lấy branch theo tenantId và status
    List<Branch> findByTenantIdAndStatus(Long tenantId, String status);

    // Kiểm tra branch có thuộc tenant không (dùng để bảo mật)
    boolean existsByIdAndTenantId(Long id, Long tenantId);

    // Lấy branch theo id và tenantId (tránh truy cập chéo tenant)
    Branch findByIdAndTenantId(Long id, Long tenantId);

    // Đếm số branch theo tenant
    long countByTenantId(Long tenantId);

    // Lấy branch đang ACTIVE theo tenant
    @Query("SELECT b FROM Branch b WHERE b.tenant.id = :tenantId AND b.status = 'ACTIVE'")
    List<Branch> findActiveBranchesByTenantId(@Param("tenantId") Long tenantId);
}