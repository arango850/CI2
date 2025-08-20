package com.estacionamiento.repositories.impl;

import java.util.List;
import java.util.Optional;

import com.estacionamiento.models.Vehiculo;
import com.estacionamiento.repositories.VehiculoRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

public class VehiculoRepositoryImpl implements VehiculoRepository {

    @PersistenceContext
    private EntityManager entityManager;


    @Override
    public List<Vehiculo> obtenerTodos() {
        return entityManager.createQuery("from Vehiculo", Vehiculo.class).getResultList();
    }

    @Override
    public Optional<Vehiculo> buscarPorId(String placa) {
        return Optional.ofNullable(entityManager.find(Vehiculo.class, placa));
    }

    @Override
    public Vehiculo guardar(Vehiculo vehiculo) {
        entityManager.persist(vehiculo);
        return vehiculo;
    }

    @Override
    public void eliminar(String placa) {
        Vehiculo vehiculo = entityManager.find(Vehiculo.class, placa);
        if (vehiculo != null) {
            entityManager.remove(vehiculo);
        }
    }
    
}
