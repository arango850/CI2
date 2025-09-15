package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesiFisica.icesiFisica.model.Role;

@Repository
public interface IRoleRepository extends  JpaRepository<Role, Long> {

}
