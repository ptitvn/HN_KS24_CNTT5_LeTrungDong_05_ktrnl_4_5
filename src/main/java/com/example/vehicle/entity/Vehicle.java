package com.example.vehicle.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String licensePlate;

    @Column(nullable = false)
    private String driverName;

    private Integer manufacturerYear;

    private LocalDate joinDate;

    private String vehicleImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private ServiceCategory category;

    private Boolean isActive;


    public Vehicle() {
    }

    public Vehicle(Long id, String licensePlate, String driverName, Integer manufacturerYear, LocalDate joinDate, String vehicleImage, ServiceCategory category, Boolean isActive) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.driverName = driverName;
        this.manufacturerYear = manufacturerYear;
        this.joinDate = joinDate;
        this.vehicleImage = vehicleImage;
        this.category = category;
        this.isActive = isActive;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public Integer getManufacturerYear() {
        return manufacturerYear;
    }

    public void setManufacturerYear(Integer manufacturerYear) {
        this.manufacturerYear = manufacturerYear;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    public String getVehicleImage() {
        return vehicleImage;
    }

    public void setVehicleImage(String vehicleImage) {
        this.vehicleImage = vehicleImage;
    }

    public ServiceCategory getCategory() {
        return category;
    }

    public void setCategory(ServiceCategory category) {
        this.category = category;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public void setIsActive(boolean b) {
    }
}
