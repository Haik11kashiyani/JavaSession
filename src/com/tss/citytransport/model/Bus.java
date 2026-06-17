package com.tss.citytransport.model;

public class Bus extends Vehicle {
    public Bus(String vehicleId, String vehicleNumber, String driverName) {
        super(vehicleId, vehicleNumber, driverName, 50, true);
    }

    @Override
    public double calculateFare(double distance) {
        return distance * 2.0;
    }
}
