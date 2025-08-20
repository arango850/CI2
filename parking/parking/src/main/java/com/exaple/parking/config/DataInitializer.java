package com.exaple.parking.config;

import com.exaple.parking.model.Driver;
import com.exaple.parking.model.Vehicle;
import com.exaple.parking.repository.DriverRepository;
import com.exaple.parking.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(DriverRepository driverRepository, VehicleRepository vehicleRepository) {
        return args -> {
            // Create Drivers
            Driver driver1 = new Driver(null, "John Doe", "Mr.", "Passport", "P123456");
            Driver driver2 = new Driver(null, "Jane Smith", "Ms.", "ID Card", "ID78910");
            Driver driver3 = new Driver(null, "Alice Johnson", "Mrs.", "Driver License", "DL56789");

            driverRepository.saveAll(List.of(driver1, driver2, driver3));

            // Create Vehicles
            Vehicle vehicle1 = new Vehicle(null, 1600, "Gasoline", "ENG1234567890", "Toyota", "Corolla", driver1);
            Vehicle vehicle2 = new Vehicle(null, 2000, "Diesel", "ENG0987654321", "Honda", "Civic", driver1);
            Vehicle vehicle3 = new Vehicle(null, 1400, "Electric", "ENG5678901234", "Tesla", "Model 3", driver2);
            
            vehicleRepository.saveAll(List.of(vehicle1, vehicle2, vehicle3));
        };
    }
}

