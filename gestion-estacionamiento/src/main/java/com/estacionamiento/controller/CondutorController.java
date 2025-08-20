package com.estacionamiento.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.estacionamiento.models.Conductor;
import com.estacionamiento.models.Vehiculo;
import com.estacionamiento.services.impl.ConductorServiceImpl;

@Controller
@RequestMapping("/conductores")
public class CondutorController {
    private ConductorServiceImpl conductorServiceImpl;

    public void setConductorService(ConductorServiceImpl conductorServiceImpl) {
        this.conductorServiceImpl = conductorServiceImpl;
    }

    @GetMapping("/conductores")
    public String listarConductores(Model model) {
        List<Conductor> conductores = conductorServiceImpl.obtenerTodos();
        model.addAttribute("conductores", conductores);
        return "conductores";
    }

    @PostMapping("/agregarConductor")
    public String agregarConductor(@RequestParam String nombre, @RequestParam String cargo, @RequestParam String tipoIdentificacion, @RequestParam String numeroIdentificacion) {
        Conductor conductor = new Conductor(nombre, cargo, tipoIdentificacion, numeroIdentificacion);
        conductorServiceImpl.guardar(conductor);
        return "redirect:/conductores";
    }

    @GetMapping("/conductores/{id}")
    public String obtenerConductor(@PathVariable Long id, Model model) {
        Optional<Conductor> conductor = conductorServiceImpl.buscarPorId(id);
        if (conductor.isPresent()) {
            List<Vehiculo> vehiculos = conductor.get().getVehiculos();
            model.addAttribute("vehiculos", vehiculos); 
            model.addAttribute("conductor", conductor);
        } else {
            // handle the case where the conductor is not found
            return "error"; // or some error page
        }
        return "detalleConductor";
    }

    
}
