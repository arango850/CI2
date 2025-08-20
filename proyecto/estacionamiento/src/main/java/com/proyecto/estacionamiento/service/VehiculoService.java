package com.proyecto.estacionamiento.service;

import com.proyecto.estacionamiento.model.Vehiculo;
import com.proyecto.estacionamiento.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository repository;

    public List<Vehiculo> obtenerTodos() {
        return repository.findAll();
    }

    public Vehiculo guardar(Vehiculo vehiculo) {
        return repository.save(vehiculo);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
