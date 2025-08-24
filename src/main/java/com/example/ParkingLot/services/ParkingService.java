package com.example.ParkingLot.services;

import com.example.ParkingLot.entities.ParkingLot;
import com.example.ParkingLot.entities.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ParkingService {

    ParkingLot parkingLot;

    @Autowired
    PaymentService paymentService;

    public ParkingService() {
        parkingLot =  new ParkingLot("A Sample Lot 1", "123 Sample Address, Sample City, Sample State, 123456");
        parkingLot.addParkingFloor(2, 50); // static for now
    }

    public Vehicle parkVehicle(Vehicle vehicle) {
        return parkingLot.parkVehicle(vehicle);
    }

    public void unparkVehicle(Vehicle vehicle) {
        int duration = parkingLot.getTimeSpentInHours(vehicle);
        paymentService.collectPayment(vehicle, duration);
        parkingLot.releaseSlot(vehicle);

    }

}
