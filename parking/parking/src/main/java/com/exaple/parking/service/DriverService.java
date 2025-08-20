package com.exaple.parking.service;

import com.exaple.parking.model.Driver;
import com.exaple.parking.repository.DriverRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DriverService {
    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Optional<Driver> getDriverByIdNumber(String idNumber) {
        return driverRepository.findByIdNumber(idNumber);
    }

    public Driver addDriver(Driver driver) {
        return driverRepository.save(driver);
    }
}

