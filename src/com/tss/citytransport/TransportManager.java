package com.tss.citytransport;

import com.tss.citytransport.model.*;
import java.util.ArrayList;
import java.util.List;

public class TransportManager {
    private List<Vehicle> vehicleList = new ArrayList<>();
    private List<Passenger> passengerList = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicleList.add(vehicle);
    }

    public void registerPassenger(Passenger passenger) {
        passengerList.add(passenger);
    }

    public List<Vehicle> getAllVehicles() { return vehicleList; }
    public List<Passenger> getAllPassengers() { return passengerList; }

    public Vehicle findVehicle(String vehicleId) {
        for (Vehicle v : vehicleList) {
            if (v.getVehicleId().equalsIgnoreCase(vehicleId)) {
                return v;
            }
        }
        return null;
    }

    public Passenger findPassenger(String passengerId) {
        for (Passenger p : passengerList) {
            if (p.getPassengerId().equalsIgnoreCase(passengerId)) {
                return p;
            }
        }
        return null;
    }

    public void bookPassenger(String passengerId, String vehicleId, double distance) throws Exception {
        if (distance <= 0) {
            throw new Exception("Operation failed: Invalid travel distance.");
        }

        Vehicle vehicle = findVehicle(vehicleId);
        if (vehicle == null) {
            throw new Exception("Operation failed: Vehicle ID not found.");
        }

        Passenger passenger = findPassenger(passengerId);
        if (passenger == null) {
            throw new Exception("Operation failed: Passenger ID not found.");
        }

        if (vehicle.isUnderMaintenance()) {
            throw new Exception("Operation failed: Vehicle is under maintenance.");
        }

        vehicle.addPassenger(passenger);
        passenger.setAssignedVehicleId(vehicleId);

        double fare = vehicle.calculateFare(distance);
        vehicle.addRevenue(fare);
    }

    public Vehicle getHighestRevenueVehicle() {
        if (vehicleList.isEmpty()) return null;
        Vehicle highest = vehicleList.get(0);
        for (Vehicle v : vehicleList) {
            if (v.getRevenue() > highest.getRevenue()) {
                highest = v;
            }
        }
        return highest;
    }

    public Vehicle getMaxOccupancyVehicle() {
        if (vehicleList.isEmpty()) return null;
        Vehicle maxOccupancy = vehicleList.get(0);
        for (Vehicle v : vehicleList) {
            int currentOccupants = v.getCapacity() - v.getAvailableSeats();
            int maxOccupants = maxOccupancy.getCapacity() - maxOccupancy.getAvailableSeats();
            if (currentOccupants > maxOccupants) {
                maxOccupancy = v;
            }
        }
        return maxOccupancy;
    }

    public List<Vehicle> getVehiclesUnderMaintenance() {
        List<Vehicle> underMaintenanceList = new ArrayList<>();
        for (Vehicle v : vehicleList) {
            if (v.isUnderMaintenance()) {
                underMaintenanceList.add(v);
            }
        }
        return underMaintenanceList;
    }
}
