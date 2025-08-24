package com.example.ParkingLot.entities;

import java.time.LocalDateTime;

public class Vehicle {
    private String registrationNumber;
    private String make;
    private ParkingSlot parkingSlot;
    private VehicleType type;
    private LocalDateTime entryTime;

    // Constructors
    public Vehicle() {}

    public Vehicle(String registrationNumber, String make) {
        this.registrationNumber = registrationNumber;
        this.make = make;
    }

    // Getters and Setters
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setId(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public void occupyParkingSlot(ParkingSlot parkingSlot) {
        this.parkingSlot = parkingSlot;
        this.setEntryTime(LocalDateTime.now());
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

}
