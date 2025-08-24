package com.example.ParkingLot.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import java.time.LocalDateTime;


@Entity
public class ParkingSlot {

    @GeneratedValue(strategy = GenerationType.AUTO)
    int slotNumber;
    LocalDateTime startTime;
    String parkedVehicleNumber;

    public ParkingSlot() {
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public void releaseSlot() {
        startTime = null;
    }

    public String getParkedVehicleNumber() {
        return parkedVehicleNumber;
    }

    public void setParkedVehicleNumber(String parkedVehicleNumber) {
        this.parkedVehicleNumber = parkedVehicleNumber;
    }

//    abstract int calculateParkingCost(int hoursParked);

}
