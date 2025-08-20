package com.example.repository;

import java.util.List;

import com.example.model.Game;

public interface IGameRepository {

    

    public List<Game> findAll();

    public Game save(Game game);

    

}
