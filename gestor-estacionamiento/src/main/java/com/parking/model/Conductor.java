package com.parking.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="conductores")
public class Conductor{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    private String cargo;
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    private String tipoIdentificación;
    public String getTipoIdentificación() {
        return tipoIdentificación;
    }

    public void setTipoIdentificación(String tipoIdentificación) {
        this.tipoIdentificación = tipoIdentificación;
    }

    private String numeroIdentificacion;

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    @OneToMany(mappedBy = "conductor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vehiculo> vehiculos;

    public Conductor(String nombre, String cargo, String tipoIdentificacion, String numeroIdentificacion){
        this.nombre= nombre;
        this.cargo= cargo;
        this.tipoIdentificación=tipoIdentificacion;
        this.numeroIdentificacion= numeroIdentificacion;
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public void setVehiculos(List<Vehiculo> vehiculos) {
        this.vehiculos = vehiculos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    
}