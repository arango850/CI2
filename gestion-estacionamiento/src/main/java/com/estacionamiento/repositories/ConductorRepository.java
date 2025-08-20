package com.estacionamiento.repositories;

import java.util.List;
import java.util.Optional;

import com.estacionamiento.models.Conductor;


public interface  ConductorRepository {
    List<Conductor> obtenerTodos();
    Optional<Conductor> buscarPorId(Long id);
    Conductor guardar(Conductor conductor);
}
