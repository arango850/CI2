package com.parking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parking.model.Conductor;
import com.parking.model.Vehiculo;
import com.parking.repository.ConductorRepository;
import com.parking.repository.VehiculoRepository;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Autowired
    private ConductorRepository conductorRepository;

    public List<Vehiculo> getAllVehiculos(){
        return vehiculoRepository.findAll();
    }

    public Optional<Vehiculo> getVehiculoByPlaca(String placa) {
        return vehiculoRepository.findById(Long.parseLong(placa));
    }

    public Vehiculo addVehiculo(Vehiculo vehiculo) {
        if (vehiculo.getConductor() == null || vehiculo.getConductor().getId() == null) {
            throw new RuntimeException("Conductor no válido o no especificado");
        }
    
        Optional<Conductor> conductor = conductorRepository.findById(vehiculo.getConductor().getId());
        if (conductor.isPresent()) {
            vehiculo.setConductor(conductor.get());
            return vehiculoRepository.save(vehiculo);
        }
        throw new RuntimeException("Conductor no encontrado");
    }
    
    
    public void deleteVehiculoByPlaca(Long id) {
        vehiculoRepository.deleteById(id);
    }

    
    
}
