package com.parking.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.parking.model.Conductor;
import com.parking.service.ConductorService;

@Controller
@RequestMapping("/conductores")
public class ConductorController {
    @Autowired
    private ConductorService conductorService;

    @GetMapping
    public List<Conductor> getAllConductores() {
        return conductorService.getAllConductores();
    }

    @GetMapping("/{identificacion}")
    public ResponseEntity<Conductor> getConductorByIdentificaction(@PathVariable String identificacion) {
        Conductor conductor = conductorService.getConductorByIdentification(identificacion);
        return (conductor != null) ? ResponseEntity.ok(conductor) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Conductor addConductor(@RequestBody Conductor conductor) {
        return conductorService.addConductor(conductor);
    }

    @GetMapping("/agregar")
    public ModelAndView mostrarFormulario() {
        return new ModelAndView("agregar-conductor");
    }

    @GetMapping("/agregar-conductor")
    public String showAgregarConductorForm() {
        return "agregarConductor";
    }

    @PostMapping("/agregar-conductor")
    public String agregarConductor(@RequestParam String nombre, @RequestParam String cargo,
                                   @RequestParam String tipoIdentificacion, @RequestParam String numeroIdentificacion,
                                   Model model) {
        boolean agregado = false;
        if (nombre != null && cargo != null && tipoIdentificacion != null && numeroIdentificacion != null &&
            !nombre.trim().isEmpty() && !cargo.trim().isEmpty() &&
            !tipoIdentificacion.trim().isEmpty() && !numeroIdentificacion.trim().isEmpty()) {

            Conductor conductor = new Conductor(nombre, cargo, tipoIdentificacion, numeroIdentificacion);
            conductorService.addConductor(conductor);
            agregado = true;
        }

        model.addAttribute("agregado", agregado);
        model.addAttribute("nombre", nombre);
        model.addAttribute("cargo", cargo);
        model.addAttribute("tipoIdentificacion", tipoIdentificacion);
        model.addAttribute("numeroIdentificacion", numeroIdentificacion);

        return "agregarConductor";
    }
}