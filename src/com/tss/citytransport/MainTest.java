package com.tss.citytransport;

import com.tss.citytransport.model.*;
import com.tss.citytransport.TransportManager;
import com.tss.Validation.ValidationForAll;
import java.util.List;

public class MainTest{
    public static void main(String[] args) {
        TransportManager manager = new TransportManager();

        while (true) {
            System.out.println("\n--- SMART TRANSPORT MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Vehicle\n2. Register Passenger\n3. Book Transport\n4. Display All Vehicles\n5. Display All Passengers\n6. Search Vehicle by ID\n7. Show System Analytics & Maintenance\n8. Exit");
            System.out.print("Select an option: ");

            int choice = ValidationForAll.inputInteger();
            if (choice < 1 || choice > 8) {
                System.out.println("Exception: Invalid menu selection. Please enter 1-8.");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Select Type: 1. Bus | 2. Taxi | 3. Metro");
                        int type = ValidationForAll.inputInteger();
                        if (type < 1 || type > 3) {
                            throw new Exception("Invalid vehicle type. Please select 1-3.");
                        }
                        System.out.print("No: ");
                        String no = ValidationForAll.inputString();
                        if (no.trim().isEmpty()) {
                            throw new Exception("Vehicle number cannot be empty.");
                        }
                        System.out.print("Driver: ");
                        String driver = ValidationForAll.inputString();
                        if (driver.trim().isEmpty()) {
                            throw new Exception("Driver name cannot be empty.");
                        }
                        String id = Vehicle.generateVehicleId();
                        if (type == 1) manager.addVehicle(new Bus(id, no, driver));
                        else if (type == 2) manager.addVehicle(new Taxi(id, no, driver));
                        else throw new Exception("Unsupported vehicle operation selection.");
                        System.out.println("Vehicle added successfully with ID: " + id);
                        break;

                    case 2:
                        System.out.print("Name: ");
                        String name = ValidationForAll.inputString();
                        if (name.trim().isEmpty()) {
                            throw new Exception("Passenger name cannot be empty.");
                        }
                        System.out.print("Age: ");
                        int age = ValidationForAll.inputInteger();
                        if (age <= 0 || age > 120) {
                            throw new Exception("Invalid age. Please enter a valid age between 1 and 120.");
                        }
                        System.out.print("Destination: ");
                        String dest = ValidationForAll.inputString();
                        if (dest.trim().isEmpty()) {
                            throw new Exception("Destination cannot be empty.");
                        }
                        String pId = Passenger.generatePassengerId();
                        manager.registerPassenger(new Passenger(pId, name, age, dest));
                        System.out.println("Passenger registered successfully with ID: " + pId);
                        break;

                    case 3:
                        System.out.print("Passenger ID: ");
                        String bPId = ValidationForAll.inputString();
                        if (bPId.trim().isEmpty()) {
                            throw new Exception("Passenger ID cannot be empty.");
                        }
                        System.out.print("Vehicle ID: ");
                        String bVId = ValidationForAll.inputString();
                        if (bVId.trim().isEmpty()) {
                            throw new Exception("Vehicle ID cannot be empty.");
                        }
                        System.out.print("Distance: ");
                        String distStr = ValidationForAll.inputString();
                        double dist;
                        try {
                            dist = Double.parseDouble(distStr);
                            if (dist <= 0) {
                                throw new Exception("Distance must be greater than 0.");
                            }
                        } catch (NumberFormatException e) {
                            throw new Exception("Invalid distance. Please enter a valid number.");
                        }
                        manager.bookPassenger(bPId, bVId, dist);
                        System.out.println("Booking finalized.");
                        break;

                    case 4:
                        for (Vehicle v : manager.getAllVehicles()) {
                            System.out.println("ID: " + v.getVehicleId() + " | Type: " + v.getClass().getSimpleName() + " | Driver: " + v.getDriverName() + " | Available Seats: " + v.getAvailableSeats() + " | Revenue: $" + v.getRevenue());
                        }
                        break;

                    case 5:
                        for (Passenger p : manager.getAllPassengers()) {
                            System.out.println("ID: " + p.getPassengerId() + " | Name: " + p.getName() + " | Assigned Vehicle: " + p.getAssignedVehicleId());
                        }
                        break;

                    case 6:
                        System.out.print("Enter Vehicle ID: ");
                        String searchId = ValidationForAll.inputString();
                        Vehicle found = manager.findVehicle(searchId);
                        if (found == null) throw new Exception("Searching failed: non-existing vehicle.");

                        System.out.println("Found -> ID: " + found.getVehicleId() + " | No: " + found.getVehicleNumber() + " | Driver: " + found.getDriverName() + " | Base Capacity: " + found.getCapacity());
                        System.out.println("Passengers Assigned:");
                        for (Passenger p : found.getPassengers()) {
                            System.out.println(" - " + p.getName() + " (ID: " + p.getPassengerId() + ")");
                        }

                        if (found.getSupportsMaintenance()) {
                            System.out.print("Toggle Maintenance Status? (yes/no): ");
                            if (ValidationForAll.inputString().equalsIgnoreCase("yes")) {
                                found.setUnderMaintenance(!found.isUnderMaintenance());
                                System.out.println("Maintenance status updated.");
                            }
                        }
                        break;

                    case 7:
                        try {
                            Vehicle topRev = manager.getHighestRevenueVehicle();
                            Vehicle topOcc = manager.getMaxOccupancyVehicle();
                            System.out.println("\n=== SYSTEM ANALYTICS & MAINTENANCE ===");
                            System.out.println("Highest Revenue Vehicle: " + (topRev != null ? topRev.getVehicleId() + " ($" + String.format("%.2f", topRev.getRevenue()) + ")" : "None"));
                            System.out.println("Maximum Occupancy Vehicle: " + (topOcc != null ? topOcc.getVehicleId() : "None"));
                            System.out.println("Total Vehicles: " + manager.getAllVehicles().size());
                            System.out.println("Total Passengers: " + manager.getAllPassengers().size());
                            System.out.println("Vehicles Under Maintenance:");
                            List<Vehicle> maintenanceList = manager.getVehiclesUnderMaintenance();
                            if (maintenanceList.isEmpty()) {
                                System.out.println(" - None");
                            } else {
                                for (Vehicle v : maintenanceList) {
                                    System.out.println(" - " + v.getVehicleId() + " (" + v.getClass().getSimpleName() + ")");
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Error retrieving analytics: " + e.getMessage());
                        }
                        break;

                    case 8:
                        System.out.println("Exiting System.");
                        return;

                    default:
                        System.out.println("Exception: Invalid menu selection.");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}