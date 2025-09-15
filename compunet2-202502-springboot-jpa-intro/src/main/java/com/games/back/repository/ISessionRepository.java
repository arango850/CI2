package com.games.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.games.back.model.Session;

@Repository
public interface ISessionRepository extends JpaRepository<Session,Long> {

    List<Session> findByStatus(String status);
    List<Session> findByLocation(String location);
}
