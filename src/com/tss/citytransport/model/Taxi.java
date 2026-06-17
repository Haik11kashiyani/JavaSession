package com.tss.citytransport.model;

public class Taxi extends Vehicle {
    public Taxi(String vehicleId, String vehicleNumber, String driverName) {
        super(vehicleId, vehicleNumber, driverName, 4, true);
    }

    @Override
    public double calculateFare(double distance) {
        return (distance * 4.5) + 3.5;
    }
}
