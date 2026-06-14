package com.example.menu_service.model;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Table(name = "combo_item", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"combo_id", "menu_item_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComboItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ================= RELATIONSHIPS =================
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "combo_id", nullable = false)
    private Combo combo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItem menuItem;

    // ================= DATA =================
    @Column(nullable = false)
    private Integer quantity;
}