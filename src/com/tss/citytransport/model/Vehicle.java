package com.tss.citytransport.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle {
    private static int vehicleCounter = 1000;
    
    private String vehicleId;
    private String vehicleNumber;
    private String driverName;
    private int capacity;
    private double revenue;
    private List<Passenger> passengers;

    private boolean supportsMaintenance;
    private boolean underMaintenance;
    
    public static String generateVehicleId() {
        return "VH" + (++vehicleCounter);
    }

    public Vehicle(String vehicleId, String vehicleNumber, String driverName, int capacity, boolean supportsMaintenance) {
        this.vehicleId = vehicleId;
        this.vehicleNumber = vehicleNumber;
        this.driverName = driverName;
        this.capacity = capacity;
        this.revenue = 0.0;
        this.passengers = new ArrayList<>();
        this.supportsMaintenance = supportsMaintenance;
        this.underMaintenance = false;
    }

    public String getVehicleId() { return vehicleId; }
    public String getVehicleNumber() { return vehicleNumber; }
    public String getDriverName() { return driverName; }
    public int getCapacity() { return capacity; }
    public double getRevenue() { return revenue; }
    public List<Passenger> getPassengers() { return passengers; }
    public boolean getSupportsMaintenance() { return supportsMaintenance; }
    public boolean isUnderMaintenance() { return underMaintenance; }

    public void setUnderMaintenance(boolean underMaintenance) throws Exception {
        if (!this.supportsMaintenance) {
            throw new Exception("Operation failed: This vehicle type does not support maintenance operations.");
        }
        this.underMaintenance = underMaintenance;
    }

    public int getAvailableSeats() {
        return this.capacity - passengers.size();
    }

    public void addPassenger(Passenger passenger) throws Exception {
        if (getAvailableSeats() <= 0) {
            throw new Exception("Booking failed: Vehicle capacity reached.");
        }
        this.passengers.add(passenger);
    }

    public void addRevenue(double amount) {
        this.revenue += amount;
    }

    public abstract double calculateFare(double distance);
}
