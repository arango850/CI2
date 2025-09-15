package com.example.demoest1.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name="RolePermissionPK")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Embeddable
public class RolePermissionPK {

    @Column(name="role_id")
    private Long roleId;

    @Column(name="permission_id")
    private Long permissionId;

}
