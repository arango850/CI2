package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.icesiFisica.icesiFisica.model.Events;

public interface IEventsRepository extends JpaRepository<Events, Long> {

}
