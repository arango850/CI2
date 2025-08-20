package com.parking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.parking.model.Vehiculo;
@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    
    List<Vehiculo> FindByConductorId(Long conductor_id);
}
