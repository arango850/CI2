package com.estacionamiento.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private String placa;

    private String cilindraje;

    private String tipoCombustible;

    private String numeroMotor;

    private String marca;

    private String modelo;

    @ManyToOne
    @JoinColumn(name = "conductor_id", nullable = false)
    private Conductor conductor;

    public Vehiculo() {
    }

    public Vehiculo(String placa, String cilindraje, String tipoCombustible, String numeroMotor, String marca, String modelo, Conductor conductor) {
        this.placa = placa;
        this.cilindraje = cilindraje;
        this.tipoCombustible = tipoCombustible;
        this.numeroMotor = numeroMotor;
        this.marca = marca;
        this.modelo = modelo;
        this.conductor = conductor;
    }

   

    public String getPlaca() {
        return placa;
    }

    public String getCilindraje() {
        return cilindraje;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public String getNumeroMotor() {
        return numeroMotor;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setCilindraje(String cilindraje) {
        this.cilindraje = cilindraje;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public void setNumeroMotor(String numeroMotor) {
        this.numeroMotor = numeroMotor;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }




}
