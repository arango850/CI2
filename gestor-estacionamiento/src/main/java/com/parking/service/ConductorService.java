package com.parking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parking.model.Conductor;
import com.parking.repository.ConductorRepository;
@Service
public class ConductorService {
    @Autowired
    private ConductorRepository conductorRepository;

    public List<Conductor> getAllConductores(){
            return conductorRepository.findAll();
        
    }

    public Conductor addConductor(Conductor conductor){
        return conductorRepository.save(conductor);
    }

    public Conductor getConductorByIdentification(String idConductorStr){
        return conductorRepository.findByNumeroIdentificacion(idConductorStr);
    }

}
