package com.icesiFisica.icesiFisica.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.icesiFisica.icesiFisica.model.Role;
import com.icesiFisica.icesiFisica.repositories.IRoleRepository;
import com.icesiFisica.icesiFisica.services.IRoleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements IRoleService {

    private final IRoleRepository roleRepository;

    @Override
    public Role createRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Role updateRole(Long id, Role roleDetails) {
        Role role = roleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));
        role.setName(roleDetails.getName());
        return roleRepository.save(role);

    }

    @Override
    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }

    
    
    
}
