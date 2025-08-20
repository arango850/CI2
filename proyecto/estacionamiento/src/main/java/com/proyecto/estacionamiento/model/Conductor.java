package com.proyecto.estacionamiento.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "conductores")
public class Conductor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String cargo;
    private String tipoIdentificacion;
    private String numeroIdentificacion;
}

