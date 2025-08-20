package com.estacionamiento.services.impl;

import java.util.List;
import java.util.Optional;

import com.estacionamiento.models.Vehiculo;
import com.estacionamiento.repositories.impl.VehiculoRepositoryImpl;
import com.estacionamiento.services.VehiculoServices;

public class VehiculoServiceImpl implements VehiculoServices {
    
    private VehiculoRepositoryImpl vehiculoRepositoryImpl;

    public void setVehiculoRepository(VehiculoRepositoryImpl vehiculoRepositoryImpl) {
        this.vehiculoRepositoryImpl = vehiculoRepositoryImpl;
    }

    @Override
    public List<Vehiculo> obtenerTodos() {
        return vehiculoRepositoryImpl.obtenerTodos();
    }

    @Override
    public Optional<Vehiculo> buscarPorId(String placa) {
        return vehiculoRepositoryImpl.buscarPorId(placa);
    }

    @Override
    public Vehiculo guardar(Vehiculo vehiculo) {
        return vehiculoRepositoryImpl.guardar(vehiculo);
    }

    @Override
    public void eliminar(String placa) {
        vehiculoRepositoryImpl.eliminar(placa);
    }
    

    

    
}
