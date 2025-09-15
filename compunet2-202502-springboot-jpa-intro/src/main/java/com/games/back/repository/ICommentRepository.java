package com.games.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.games.back.model.Comment;
import com.games.back.model.User;

@Repository
public interface ICommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByUser(User user);

}
