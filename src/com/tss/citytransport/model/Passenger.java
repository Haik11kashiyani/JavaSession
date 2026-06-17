package com.tss.citytransport.model;

public class Passenger {
    private static int passengerCounter = 2000;
    
    private String passengerId;
    private String name;
    private int age;
    private String destination;
    private String assignedVehicleId;
    
    public static synchronized String generatePassengerId() {
        return "P" + (++passengerCounter);
    }

    public Passenger(String passengerId, String name, int age, String destination) {
        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
        this.destination = destination;
        this.assignedVehicleId = "None";
    }

    public String getPassengerId() { return passengerId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDestination() { return destination; }
    public String getAssignedVehicleId() { return assignedVehicleId; }

    public void setAssignedVehicleId(String assignedVehicleId) {
        this.assignedVehicleId = assignedVehicleId;
    }
}
