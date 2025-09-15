package com.games.back.services.impl;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import com.games.back.model.Session;
import com.games.back.repository.ISessionRepository;
import com.games.back.services.ISessionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements ISessionService{

    private final ISessionRepository sessionRepository;

    private final Logger logger = Logger.getLogger(SessionServiceImpl.class.getName());

    @Override
    public List<Session> findByStatus(String status) {
        logger.info("Fetching sessions with status: " + status);
        return sessionRepository.findByStatus(status);
    }

    @Override
    public List<Session> findByLocation (String location){
        return sessionRepository.findByLocation(location);
    }
}
