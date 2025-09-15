package com.example.demoest1.services;

import java.util.List;

import com.example.demoest1.model.User;

public interface IUserService {

    List<User> findAll();
    User findById(Long id);
    User save(User user);
    void deleteById(Long id);
    
}
