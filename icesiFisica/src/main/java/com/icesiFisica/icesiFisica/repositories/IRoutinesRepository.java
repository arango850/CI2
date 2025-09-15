package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesiFisica.icesiFisica.model.Routines;

@Repository
public interface IRoutinesRepository extends JpaRepository<Routines, Long> {

}
