package com.icesiFisica.icesiFisica.services;

import java.util.List;

import com.icesiFisica.icesiFisica.model.Role;

public interface IRoleService {

    Role createRole(Role role);
    List<Role> getAllRoles();
    Role updateRole( Long id, Role roleDetails);
    void deleteRole(Long id);

}
