package com.games.back.repository;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.games.back.model.Comment;
import com.games.back.model.User;

@Repository
public interface ICommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByUser(User user);

    @Query("SELECT c FROM Comment c WHERE c.game.id = :gameId AND c.createdAt > :date")
    List<Comment> findByGameIdAndCreatedAtAfter(@Param("gameId") Long gameId, @Param("date") Timestamp date);
}
