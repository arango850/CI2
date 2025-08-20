package com.example.services;

import java.util.List;

import com.example.model.Game;

public interface IGameService {

    public List<Game> findAll();

    public void save(Game game);

    

}
