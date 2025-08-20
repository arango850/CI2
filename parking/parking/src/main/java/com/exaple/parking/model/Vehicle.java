package com.exaple.parking.model;

import jakarta.persistence.*;

@Entity
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    

    @Column(unique = true)
    private String licensePlate;
    

    private int cylinderCapacity;
    

    private String fuelType;
    

    private String engineNumber;
    

    private String make;
    

    private String model;

    

    public Vehicle(String licensePlate, int cylinderCapacity, String fuelType, String engineNumber,
            String make, String model, Driver driver) {
        this.licensePlate = licensePlate;
        this.cylinderCapacity = cylinderCapacity;
        this.fuelType = fuelType;
        this.engineNumber = engineNumber;
        this.make = make;
        this.model = model;
        this.driver = driver;
    }

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Constructors, Getters, and Setters
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }
    public String getEngineNumber() {
        return engineNumber;
    }

    public void setEngineNumber(String engineNumber) {
        this.engineNumber = engineNumber;
    }
    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }
    public int getCylinderCapacity() {
        return cylinderCapacity;
    }

    public void setCylinderCapacity(int cylinderCapacity) {
        this.cylinderCapacity = cylinderCapacity;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
