package com.estacionamiento.services;

import java.util.List;
import java.util.Optional;

import com.estacionamiento.models.Vehiculo;



public interface  VehiculoServices {
    List<Vehiculo> obtenerTodos();
    Optional<Vehiculo> buscarPorId(String placa);
    Vehiculo guardar(Vehiculo vehiculo);
    void eliminar(String placa);
    

}
