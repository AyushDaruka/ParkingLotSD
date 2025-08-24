package com.example.ParkingLot.controllers;

import com.example.ParkingLot.entities.Vehicle;
import com.example.ParkingLot.services.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ParkingRestController {

    @Autowired
    ParkingService parkingService;

    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }

    @PostMapping("/vehicle/park")
    public Vehicle parkVehicle(@RequestBody Vehicle vehicle) {
        // Logic to park the vehicle
        return parkingService.parkVehicle(vehicle);
    }

    @PostMapping("/vehicle/unpark")
    public void unparkVehicle(@RequestBody Vehicle vehicle) {
        // Logic to park the vehicle
        parkingService.unparkVehicle(vehicle);
    }
}
