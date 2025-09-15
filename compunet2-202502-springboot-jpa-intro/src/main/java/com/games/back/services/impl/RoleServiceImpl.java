package com.games.back.services.impl;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import com.games.back.model.Role;
import com.games.back.repository.IRoleRepository;
import com.games.back.services.IRoleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements IRoleService{

    private final Logger logger = Logger.getLogger(RoleServiceImpl.class.getName());
    private final IRoleRepository roleRepository;
    
    @Override
    public List<Role> findRolesWithUsers() {
        // TODO Auto-generated method stub
        logger.info("Fetching roles with at least one user");
        return roleRepository.findRolesWithUser();
    }

}
