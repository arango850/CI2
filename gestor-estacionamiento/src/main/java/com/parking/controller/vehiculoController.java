package com.parking.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.parking.model.Vehiculo;
import com.parking.service.VehiculoService;

@RestController
@RequestMapping("/vehiculos")
public class vehiculoController {
    
    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping
    public List<Vehiculo> getAllVehiculos() {
        return vehiculoService.getAllVehiculos();
    }

    @GetMapping("/{placa}")
    public ResponseEntity<Vehiculo> getVehiculoByPlaca(@PathVariable String placa) {
        Optional<Vehiculo> vehiculo = vehiculoService.getVehiculoByPlaca(placa);
        return vehiculo.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{conductorId}")
    public ResponseEntity<Vehiculo> addVehiculo(@PathVariable Long conductorId, @RequestBody Vehiculo vehiculo) {
        try {
            Vehiculo nuevoVehiculo = vehiculoService.addVehiculo(vehiculo);
            return ResponseEntity.ok(nuevoVehiculo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehiculoByPlaca(@PathVariable Long id) {
        vehiculoService.deleteVehiculoByPlaca(id);
        return ResponseEntity.noContent().build();
    }
}
