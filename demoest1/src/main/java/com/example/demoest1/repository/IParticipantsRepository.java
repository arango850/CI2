package com.example.demoest1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoest1.model.Participants;

public interface IParticipantsRepository extends JpaRepository<Participants, Long> {

}
