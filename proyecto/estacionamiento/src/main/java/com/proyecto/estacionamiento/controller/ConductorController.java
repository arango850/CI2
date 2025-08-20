package com.proyecto.estacionamiento.controller;

import com.proyecto.estacionamiento.model.Conductor;
import com.proyecto.estacionamiento.service.ConductorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/conductores")
public class ConductorController {

    @Autowired
    private ConductorService service;

    @GetMapping
    public List<Conductor> listar() {
        return service.obtenerTodos();
    }

    @PostMapping
    public Conductor agregar(@RequestBody Conductor conductor) {
        return service.guardar(conductor);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}

