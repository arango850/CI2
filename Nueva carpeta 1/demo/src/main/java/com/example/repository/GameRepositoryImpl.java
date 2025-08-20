package com.example.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.model.Game;

@Component
public class GameRepositoryImpl implements IGameRepository {

    private List<Game> games = new ArrayList<>();

    @Override
    public List<Game> findAll(){
        return games;
    }

    @Override
    public Game save(Game game){
        games.add(game);
        return game;
    }
}
