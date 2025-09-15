package com.games.back.services;

import java.util.List;

import com.games.back.model.Session;

public interface ISessionService {

    List<Session> findByStatus(String status);
    List<Session> findByLocation(String location);
}
