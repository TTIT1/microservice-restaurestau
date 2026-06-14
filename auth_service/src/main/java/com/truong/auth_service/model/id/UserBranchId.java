package com.truong.auth_service.model.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable @Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class UserBranchId implements Serializable {
 @Column(name = "user_id") private Long userId;
 @Column(name = "branch_id") private Long branchId;
}
