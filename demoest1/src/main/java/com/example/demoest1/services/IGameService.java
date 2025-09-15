package com.example.demoest1.services;

import java.util.List;

import com.example.demoest1.model.Game;

public interface IGameService {

    List<Game> removeDefaultGames();
    Game save(Game game);
    
}
