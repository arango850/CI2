package com.proyecto.estacionamiento.repository;

import com.proyecto.estacionamiento.model.Conductor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConductorRepository extends JpaRepository<Conductor, Long> {
}

