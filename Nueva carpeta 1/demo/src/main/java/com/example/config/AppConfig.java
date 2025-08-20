package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.repository.GameRepositoryImpl;
import com.example.repository.IGameRepository;
import com.example.services.GameServiceImpl;
import com.example.services.IGameService;

@Configuration
public class AppConfig {

    @Bean
    public IGameRepository gameRepository(){
        return new GameRepositoryImpl();
    
    }

    @Bean
    public IGameService gameService(){
        return new GameServiceImpl(gameRepository());
    }
}
