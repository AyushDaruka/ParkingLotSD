package com.example.ParkingLot.services;

import com.example.ParkingLot.entities.Vehicle;
import org.springframework.stereotype.Service;
import com.example.ParkingLot.entities.VehicleType;

@Service
public class PaymentService {

    public boolean collectPayment(Vehicle vehicle, int duration) {
        int fee = calculateParkingFee(vehicle, duration);
        //logic for payment collection
        System.out.println("Parking fee for vehicle: " + vehicle + " is: " + fee);
        return true;
    }
    int calculateParkingFee(Vehicle vehicle, int duration) {
        // Dummy implementation
        int parkingRatePerHour = 10; // Example rate

        switch(vehicle.getType()) {
            case FOUR_WHEELER:
                parkingRatePerHour = 30;
                break;
            case TWO_WHEELER:
                parkingRatePerHour = 15;
                break;
            case TRUCK:
                parkingRatePerHour = 50;
                break;
        }
        System.out.println("Collecting payment for " + vehicle.getType() + " + type "  + vehicle.getRegistrationNumber() +  " for duration: " + duration + " hours.");
        return parkingRatePerHour * duration;
    }
}
