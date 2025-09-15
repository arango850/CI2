package com.example.demoest1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoest1.model.Comments;

public interface ICommentsRepository extends JpaRepository<Comments, Long> {

}
