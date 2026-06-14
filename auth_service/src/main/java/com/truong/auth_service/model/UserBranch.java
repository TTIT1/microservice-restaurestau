package com.truong.auth_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_branch")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserBranch {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @ManyToOne
 @JoinColumn(name = "user_id", nullable = false)
 private User user;

 @Column(name = "branch_id", nullable = false)
 private Long branchId;

 @Column(name = "is_default")
 private Boolean isDefault;
}
