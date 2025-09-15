package com.games.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.games.back.model.Game;


@Repository
public interface IGameRepository extends JpaRepository<Game, Long> {
    List<Game> findByCategory(String category);
    @Query("SELECT g FROM Game g WHERE g.minPlayers >= :min AND g.maxPlayers <= :max")
    List<Game> findByPlayersRange(@Param("min") int min, @Param("max") int max);
}
