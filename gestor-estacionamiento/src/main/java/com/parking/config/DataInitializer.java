package com.parking.config;

import com.parking.model.Conductor;
import com.parking.model.Vehiculo;
import com.parking.service.ConductorService;
import com.parking.service.VehiculoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ConductorService conductorService, VehiculoService vehiculoService) {
        return args -> {
            // Creando 3 conductores
            Conductor conductor1 = new Conductor("Juan Pérez", "Empleado", "Cédula", "1001");
            Conductor conductor2 = new Conductor("Ana Gómez", "Gerente", "Cédula", "1002");
            Conductor conductor3 = new Conductor("Carlos Díaz", "Supervisor", "Cédula", "1003");

            conductor1 = conductorService.addConductor(conductor1);
            conductor2 = conductorService.addConductor(conductor2);
            conductor3 = conductorService.addConductor(conductor3);

            // Creando 9 vehículos y asignándolos a conductores
            vehiculoService.addVehiculo(new Vehiculo("ABC123", 1600, "Gasolina", "MOT001", "Toyota", 2020, conductor1));
            vehiculoService.addVehiculo(new Vehiculo("DEF456", 1800, "Diésel", "MOT002", "Honda", 2018, conductor1));
            vehiculoService.addVehiculo(new Vehiculo("GHI789", 2000, "Gasolina", "MOT003", "Ford", 2019, conductor1));

            vehiculoService.addVehiculo(new Vehiculo("JKL012", 1500, "Gasolina", "MOT004", "Nissan", 2021, conductor2));
            vehiculoService.addVehiculo(new Vehiculo("MNO345", 1700, "Eléctrico", "MOT005", "Tesla", 2022, conductor2));
            vehiculoService.addVehiculo(new Vehiculo("PQR678", 1400, "Híbrido", "MOT006", "Kia", 2020, conductor2));

            vehiculoService.addVehiculo(new Vehiculo("STU901", 1900, "Diésel", "MOT007", "Mazda", 2017, conductor3));
            vehiculoService.addVehiculo(new Vehiculo("VWX234", 1300, "Gasolina", "MOT008", "Chevrolet", 2016, conductor3));
            vehiculoService.addVehiculo(new Vehiculo("YZA567", 2200, "Gasolina", "MOT009", "BMW", 2023, conductor3));

            System.out.println("🚗 Datos iniciales insertados correctamente.");
        };
    }
}
