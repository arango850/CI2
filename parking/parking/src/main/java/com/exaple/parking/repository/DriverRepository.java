package com.exaple.parking.repository;

import com.exaple.parking.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    Optional<Driver> findByIdNumber(String idNumber);
}
