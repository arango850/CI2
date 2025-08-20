package com.estacionamiento.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.estacionamiento.models.Conductor;
import com.estacionamiento.models.Vehiculo;
import com.estacionamiento.services.impl.VehiculoServiceImpl;

import jakarta.persistence.Entity;

@Entity
@RequestMapping("/vehiculos")
public class VehiculoController {
    private VehiculoServiceImpl vehiculoServiceImpl;

    public void setVehiculoService(VehiculoServiceImpl vehiculoServiceImpl) {
        this.vehiculoServiceImpl = vehiculoServiceImpl;
    }

    @GetMapping("/vehiculos")
    public String listarVehiculos(Model model) {
        List<Vehiculo> vehiculos = vehiculoServiceImpl.obtenerTodos();
        model.addAttribute("vehiculos", vehiculos);
        return "vehiculos";
    }

    @PostMapping("/agregarVehiculo")
    public String agregarVehiculo(@RequestParam String placa, @RequestParam String cilindraje, @RequestParam String tipoCombustible, @RequestParam String numeroMotor, @RequestParam String marca, @RequestParam String modelo, @RequestParam Long condutorId) {
        Conductor conductor = new Conductor();
        conductor.setId(condutorId);
        Vehiculo vehiculo = new Vehiculo();
        vehiculoServiceImpl.guardar(vehiculo);
        return "redirect:/vehiculos";
    }

    @GetMapping("/vehiculos/{placa}")
    public String obtenerVehiculo(@PathVariable String placa, Model model) {
        Optional<Vehiculo> vehiculo = vehiculoServiceImpl.buscarPorId(placa);
        if (vehiculo != null) {
            model.addAttribute("vehiculo", vehiculo);
        } else {
            // handle the case where the vehiculo is not found
            return "error"; // or some error page
        }
        return "detalleVehiculo";
    }

    @DeleteMapping("/vehiculos/{placa}")
    public String eliminarVehiculo(@PathVariable String placa) {
        vehiculoServiceImpl.eliminar(placa);
        return "redirect:/vehiculos";
    }
    
}