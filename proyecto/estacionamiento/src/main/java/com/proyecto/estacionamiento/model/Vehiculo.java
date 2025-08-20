package com.proyecto.estacionamiento.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "vehiculos")
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String placa;
    private int cilindraje;
    private String tipoCombustible;
    private String numeroMotor;
    private String marca;
    private int modelo;

    @ManyToOne
    @JoinColumn(name = "conductor_id", nullable = false)
    private Conductor conductor;
}

