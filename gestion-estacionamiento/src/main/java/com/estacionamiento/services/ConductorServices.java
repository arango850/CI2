package com.estacionamiento.services;

import java.util.List;
import java.util.Optional;

import com.estacionamiento.models.Conductor;

public interface  ConductorServices {
    
    List<Conductor> obtenerTodos();

    Optional<Conductor> buscarPorId(Long id);

    Conductor guardar(Conductor conductor);
}
