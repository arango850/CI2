package com.exaple.parking.service;

import com.exaple.parking.model.Vehicle;
import com.exaple.parking.model.Driver;
import com.exaple.parking.repository.VehicleRepository;
import com.exaple.parking.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;

    public VehicleService(VehicleRepository vehicleRepository, DriverRepository driverRepository) {
        this.vehicleRepository = vehicleRepository;
        this.driverRepository = driverRepository;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Optional<Vehicle> getVehicleByLicensePlate(String licensePlate) {
        return vehicleRepository.findByLicensePlate(licensePlate);
    }

    public Vehicle addVehicleToDriver(Long driverId, Vehicle vehicle) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
        vehicle.setDriver(driver);
        return vehicleRepository.save(vehicle);
    }

    public void deleteVehicleByLicensePlate(String licensePlate) {
        vehicleRepository.findByLicensePlate(licensePlate)
                .ifPresent(vehicleRepository::delete);
    }
}

