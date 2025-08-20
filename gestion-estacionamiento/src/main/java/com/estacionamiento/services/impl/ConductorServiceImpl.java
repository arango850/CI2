package com.estacionamiento.services.impl;

import java.util.List;
import java.util.Optional;

import com.estacionamiento.models.Conductor;
import com.estacionamiento.repositories.impl.CondutorRepositoryImpl;
import com.estacionamiento.services.ConductorServices;

public class ConductorServiceImpl implements ConductorServices{
    
    private CondutorRepositoryImpl conductorRepositoryImpl;

    public void setConductorRepository(CondutorRepositoryImpl conductorRepositoryImpl) {
        this.conductorRepositoryImpl = conductorRepositoryImpl;
    }

    @Override
    public List<Conductor> obtenerTodos() {
        return conductorRepositoryImpl.obtenerTodos();
    }

    @Override
    public Optional<Conductor> buscarPorId(Long id) {
        return conductorRepositoryImpl.buscarPorId(id);
    }

    @Override
    public Conductor guardar(Conductor conductor) {
        return conductorRepositoryImpl.guardar(conductor);
    }
    
}
