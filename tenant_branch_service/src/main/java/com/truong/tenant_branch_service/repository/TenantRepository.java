package com.truong.tenant_branch_service.repository;

import com.truong.tenant_branch_service.model.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {

    // Kiểm tra tenant tồn tại theo email
    boolean existsByEmail(String email);

    // Tìm tenant theo email
    Optional<Tenant> findByEmail(String email);

    // Tìm tenant theo status
    List<Tenant> findByStatus(String status);

    // Kiểm tra tên tenant đã tồn tại chưa
    boolean existsByName(String name);
}