package com.proyecto.estacionamiento.service;

import com.proyecto.estacionamiento.model.Conductor;
import com.proyecto.estacionamiento.repository.ConductorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConductorService {

    @Autowired
    private ConductorRepository repository;

    public List<Conductor> obtenerTodos() {
        return repository.findAll();
    }

    public Conductor guardar(Conductor conductor) {
        return repository.save(conductor);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
