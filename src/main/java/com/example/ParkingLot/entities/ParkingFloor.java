package com.example.ParkingLot.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import java.util.HashMap;
import java.util.HashSet;

import static java.util.stream.IntStream.range;

@Entity
public class ParkingFloor {

    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    private HashMap<VehicleType, HashSet<ParkingSlot>> availableParkingSlots;
    private HashSet<ParkingSlot> occupiedParkingSlots;

    public ParkingFloor() {
        this.id = id;
        this.availableParkingSlots = new HashMap<>();
        this.occupiedParkingSlots = new HashSet<>();
        for(VehicleType type : VehicleType.values()) {
            availableParkingSlots.put(type, new HashSet<>());
        }
    }

    public int getId() {
        return id;
    }

    public ParkingSlot getAvailableParkingSlot(VehicleType vehicleType) {
        if(availableParkingSlots.get(vehicleType).isEmpty())
            return null;
        else {
            ParkingSlot slot = availableParkingSlots.get(vehicleType).iterator().next();
            availableParkingSlots.get(vehicleType).remove(slot);
            occupiedParkingSlots.add(slot);
            return slot;
        }
    }

    public boolean releaseParkingSlot(Vehicle vehicle) {
        ParkingSlot slot = vehicle.getParkingSlot();
        if(occupiedParkingSlots.contains(slot)) {
            occupiedParkingSlots.remove(slot);
            availableParkingSlots.get(vehicle.getType()).add(slot);
            return true;
        }
        return false;
    }

    public int getAvailableCapacity(VehicleType type) {
        return availableParkingSlots.get(type).size();
    }

    public int getOccupiedSlots() {
        return occupiedParkingSlots.size();
    }

    void addParkingSlots(VehicleType type, int count) {
        range(0, count).forEach(i -> availableParkingSlots.get(type).add(new ParkingSlot()));
    }
}
