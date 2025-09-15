package com.icesiFisica.icesiFisica.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.icesiFisica.icesiFisica.model.Role;
import com.icesiFisica.icesiFisica.model.User;
import com.icesiFisica.icesiFisica.repositories.IRoleRepository;
import com.icesiFisica.icesiFisica.repositories.IUserRepository;
import com.icesiFisica.icesiFisica.services.IUserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements  IUserService {
    @Autowired
    private final IUserRepository userRepository;
    @Autowired
    private final IRoleRepository roleRepository;
    @Override
    public User createUser(User user) {
        if (user.getRole() == null || user.getRole().getId()== null){
            throw new IllegalArgumentException("El usuario debe tener un rol asignado");
        }
        Optional<Role> role = roleRepository.findById(user.getRole().getId());
        if(role.isEmpty()){
            throw new IllegalArgumentException("El rol especificado no existe.");
        }
        user.setRole(role.get());
        return userRepository.save(user); 
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Usuario no encontrado"));
        user.setName(userDetails.getName());
        user.setLastName(userDetails.getLastName());
        user.setEmail(userDetails.getEmail());
        user.setPassword(userDetails.getPassword());
        user.setActive(userDetails.isActive());
        if(userDetails.getRole() != null && userDetails.getId() != null){
            Role role = roleRepository.findById(userDetails.getRole().getId()).orElseThrow(()-> new IllegalArgumentException("Rol no encontrado"));
            user.setRole(role);
        }
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}
