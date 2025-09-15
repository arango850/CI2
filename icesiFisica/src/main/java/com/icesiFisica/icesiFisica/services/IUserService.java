package com.icesiFisica.icesiFisica.services;

import java.util.List;

import com.icesiFisica.icesiFisica.model.User;

public interface IUserService {

    User createUser(User user);
    List<User> getAllUsers();
    User updateUser(Long id, User userDetails);
    void deleteUser(Long id);
}
