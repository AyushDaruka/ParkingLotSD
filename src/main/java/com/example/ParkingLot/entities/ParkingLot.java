package com.example.ParkingLot.entities;

import jakarta.persistence.Entity;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@Entity
public class ParkingLot {
    private String name;
    private String address;
    List<ParkingFloor> floors;
    HashMap<String, Vehicle> parkedVehicles = new HashMap<>();

    public ParkingLot(String parkingLotName, String address) {
        this.name = parkingLotName;
        this.address = address;
        this.floors = new ArrayList<ParkingFloor>();
    }

    public String getParkingLotName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getAvailableCapacity(Vehicle vehicle) {
        VehicleType vehicleType = vehicle.getType();
        return floors.stream().mapToInt(floor -> floor.getAvailableCapacity(vehicleType)).sum();
    }

    public int getOccupiedSpotsCount() {
        return floors.stream().mapToInt(ParkingFloor::getOccupiedSlots).sum();
    }

    public Vehicle parkVehicle(Vehicle vehicle) {
        ParkingSlot slot = getNextAvailableSlot(vehicle);
        vehicle.occupyParkingSlot(slot);
        parkedVehicles.put(vehicle.getRegistrationNumber(), vehicle);
        return vehicle;
    }

    private ParkingSlot getNextAvailableSlot(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            ParkingSlot slot = floor.getAvailableParkingSlot(vehicle.getType());
            if (slot != null) {
                return slot;
            }
        }
        throw new IllegalStateException("No available slots for vehicle type: " + vehicle.getType());
    }

    public void releaseSlot(Vehicle vehicle) {
        for(ParkingFloor f : floors) {
            if(f.releaseParkingSlot(vehicle)) {
                return;
            }
        }
        throw new IllegalStateException("Vehicle not found in any parking floor");
    }

    public int getTimeSpentInHours(Vehicle vehicle) {
        LocalDateTime startTime = vehicle.getEntryTime();
        LocalDateTime endTime = LocalDateTime.now();
        Duration duration = Duration.between(startTime, endTime);
        return (int) Math.floor(duration.toMinutes() / 60.00);
    }

    public void addParkingFloor(ParkingFloor floor) {
        this.floors.add(floor);
    }

    public void addParkingFloor(int numberOfFloors, HashMap<VehicleType, Integer> slotsPerTypeEveryFloor) {
        for(int i = 0; i < numberOfFloors; i++) {
            ParkingFloor floor = new ParkingFloor();
            for(VehicleType type : slotsPerTypeEveryFloor.keySet()) {
                floor.addParkingSlots(type, slotsPerTypeEveryFloor.get(type));
            }
            this.floors.add(floor);
        }
    }

    public void addParkingFloor(int numberOfFloors, int slotsPerTypeEveryFloor) {
        for(int i = 0; i < numberOfFloors; i++) {
            ParkingFloor floor = new ParkingFloor();
            for(VehicleType type : VehicleType.values()) {
                floor.addParkingSlots(type, slotsPerTypeEveryFloor);
            }
            this.floors.add(floor);
        }
    }


}
