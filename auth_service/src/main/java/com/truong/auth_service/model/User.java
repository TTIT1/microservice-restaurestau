package com.truong.auth_service.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// ===== Jakarta Persistence =====
// ===== Lombok =====
// ===== Project Imports =====

@Entity
@Table(
    name = "users",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"tenant_id", "username"})
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    // =========================
    // ========== ID ===========
    // =========================
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // ===== RELATIONSHIPS =====
    // =========================

    @Column(name = "tenant_id")
    private Long tenantId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    // =========================
    // ===== BASIC FIELDS ======
    // =========================

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name")
    private String fullName;

    private String phone;
    private String email;

    @Column(nullable = false)
    private String status;

    // =========================
    // ===== AUDIT FIELDS ======
    // =========================

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // =========================
    // ====== COLLECTIONS ======
    // =========================

    @Builder.Default
    @OneToMany(mappedBy = "user")
    private List<UserBranch> userBranches = new ArrayList<>();

}
