package com.truong.tenant_branch_service.model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Branch")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // GIỮ vì Tenant cùng service
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String address;

    private String phone;

    @Column(nullable = false)
    private String timezone;

    @Column(nullable = false)
    private String status; // ACTIVE, CLOSED, INACTIVE

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // BỎ HẾT các @OneToMany sang service khác:
    // ❌ RestaurantTable   → table-service tự lưu branchId
    // ❌ TableGroup        → table-service tự lưu branchId
    // ❌ Reservation       → table-service tự lưu branchId
    // ❌ Shift             → operations-service tự lưu branchId
    // ❌ Orders            → order-service tự lưu branchId
    // ❌ KitchenTicket     → order-service tự lưu branchId
    // ❌ QRSession         → order-service tự lưu branchId
    // ❌ Inventory         → inventory-service tự lưu branchId
    // ❌ InventoryTransaction → inventory-service tự lưu branchId
    // ❌ DailyRevenue      → operations-service tự lưu branchId
    // ❌ UserBranch        → user-service tự lưu branchId
}