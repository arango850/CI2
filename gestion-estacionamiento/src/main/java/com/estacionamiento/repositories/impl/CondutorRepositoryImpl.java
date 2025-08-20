package com.estacionamiento.repositories.impl;

import java.util.List;
import java.util.Optional;

import com.estacionamiento.models.Conductor;
import com.estacionamiento.repositories.ConductorRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

public class CondutorRepositoryImpl implements ConductorRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Conductor> obtenerTodos() {
        return entityManager.createQuery("from Conductor", Conductor.class).getResultList();
    }

    @Override
    public Optional<Conductor> buscarPorId(Long id) {
        return Optional.ofNullable(entityManager.find(Conductor.class, id));
    }

    @Override
    public Conductor guardar(Conductor conductor) {
        entityManager.persist(conductor);
        return conductor;
    }

    
    
}
