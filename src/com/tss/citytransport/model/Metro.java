package com.tss.citytransport.model;

public class Metro extends Vehicle {
    public Metro(String vehicleId, String vehicleNumber, String driverName) {
        super(vehicleId, vehicleNumber, driverName, 500, false);
    }

    @Override
    public double calculateFare(double distance) {
        return 15.0 + (distance * 0.5);
    }
}
