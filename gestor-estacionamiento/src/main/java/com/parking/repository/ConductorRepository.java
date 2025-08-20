package com.parking.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.parking.model.Conductor;
@Repository
public interface ConductorRepository extends JpaRepository<Conductor, Long> {
    
     Conductor findByNumeroIdentificacion(String numeroIdentificacion);
}
