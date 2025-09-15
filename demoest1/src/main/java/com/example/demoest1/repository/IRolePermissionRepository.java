package com.example.demoest1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoest1.model.RolePermission;
import com.example.demoest1.model.RolePermissionPK;

public interface IRolePermissionRepository extends JpaRepository<RolePermission, RolePermissionPK> {

}
