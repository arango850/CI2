package com.example.demoest1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demoest1.model.Permission;

@Repository
public interface IPermissionRepository  extends JpaRepository<Permission, Long>{

}
