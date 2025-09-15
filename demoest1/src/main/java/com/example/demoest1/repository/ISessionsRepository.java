package com.example.demoest1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoest1.model.Sessions;

public interface ISessionsRepository extends JpaRepository<Sessions, Long>{

}
