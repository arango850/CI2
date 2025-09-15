package com.games.back.services;

import java.sql.Timestamp;
import java.util.List;

import com.games.back.model.User;

public interface IUserService {
    
    List<User> findAll();
    User findById(Long id);
    User save(User user);
    void deleteById(Long id);
    List<User> findAllPage(int page, int size);
    List<User> findUsernameContaining(String username);
    List<User> findByCreaterAtAfter(Timestamp date);
    //List<Role> findRolesWithUsers();
    List<User> findByRoleName(String roleName);
}
