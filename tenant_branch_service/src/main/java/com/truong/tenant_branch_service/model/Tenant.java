package com.truong.tenant_branch_service.model;

import com.truong.tenant_branch_service.common.model.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Tenant", schema = "public")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tenant extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    private Long userId;

    @Column(unique = true)
    private String schemaName;

    @Column(nullable = false)
    private String status; // ACTIVE, SUSPENDED, TRIAL

    @Column(nullable = false)
    private String plan; // BASIC, PRO, ENTERPRISE

    // GIỮ Branch vì Branch thuộc Tenant service
    @OneToMany(mappedBy = "tenant", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Branch> branches = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (this.status == null) this.status = "TRIAL";
        if (this.plan == null) this.plan = "BASIC";
    }
}
