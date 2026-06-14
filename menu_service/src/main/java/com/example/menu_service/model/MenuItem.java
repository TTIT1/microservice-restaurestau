package com.example.menu_service.model;

//import com.truong.restaurant_saas_backend.inventory.model.Recipe;
//import com.truong.restaurant_saas_backend.order_flow.model.OrderItem;
//import com.truong.restaurant_saas_backend.tenant_branch.model.Tenant;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "menu_item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;


    @Column(name = "tenant_id", nullable = false, updatable = false)
    private Long tenantId;

    @Column(name = "branch_id", nullable = false)
    private Long branchId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(unique = true) // SKU nên là duy nhất để quản lý mã món
    private String sku;

    @Column(name = "kitchen_station")
    private String kitchenStation; // Ví dụ: "Bếp Á", "Quầy Bar"

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // Quan hệ với các thành phần khác

    @ElementCollection
    @CollectionTable(name = "menu_item_recipes", joinColumns = @JoinColumn(name = "menu_item_id"))
    @Column(name = "recipe_id")
    @Builder.Default
    private List<Long> recipes = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "menu_item_order_items", joinColumns = @JoinColumn(name = "menu_item_id"))
    @Column(name = "order_item_id")
    @Builder.Default
    private List<Long> orderItems = new ArrayList<>();

    @OneToMany(mappedBy = "menuItem", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<MenuItemAddon> addons = new ArrayList<>();
}
