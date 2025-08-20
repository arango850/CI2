package com.proyecto.estacionamiento.controller;

import com.proyecto.estacionamiento.model.Vehiculo;
import com.proyecto.estacionamiento.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoService service;

    @GetMapping
    public List<Vehiculo> listar() {
        return service.obtenerTodos();
    }

    @PostMapping
    public Vehiculo agregar(@RequestBody Vehiculo vehiculo) {
        return service.guardar(vehiculo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}

