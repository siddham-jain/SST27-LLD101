import models.*;
import stratergy.*;
import decorators.*;
import exceptions.ParkingSlotNotAvailableException;
import java.util.Scanner;
import java.time.LocalDateTime;

public class App {
    private static ParkingLot parkingLot;
    private static Scanner scanner;

    public static void main(String[] args) throws Exception {
        scanner = new Scanner(System.in);
        initializeParkingLot();

        while (true) {
            System.out.println("\n=== Parking Lot Menu ===");
            System.out.println("1. Enter Parking Lot");
            System.out.println("2. Exit Parking Lot");
            System.out.println("3. View Parking Status");
            System.out.println("4. Exit System");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            try {
                switch (choice) {
                    case 1:
                        enterParkingLot();
                        break;
                    case 2:
                        exitParkingLot();
                        break;
                    case 3:
                        viewParkingStatus();
                        break;
                    case 4:
                        System.out.println("Thank you for using Smart Parking Lot System!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void initializeParkingLot() {
        parkingLot = new ParkingLot("Parking Lot");
        
        // Create floors with different slot types
        ParkingFloor floor1 = new ParkingFloor(1);
        ParkingFloor floor2 = new ParkingFloor(2);
        
        // Add small slots (for bikes and cycles)
        for (int i = 1; i <= 10; i++) {
            ParkingSlot slot = new ParkingSlot.ParkingSlotBuilder(i, SlotType.SMALL)
                    .withAvailability(true).build();
            floor1.addSlot(slot);
        }
        
        // Add medium slots (for cars)
        for (int i = 11; i <= 20; i++) {
            ParkingSlot slot = new ParkingSlot.ParkingSlotBuilder(i, SlotType.MEDIUM)
                    .withAvailability(true).build();
            floor1.addSlot(slot);
        }
        
        // Add big slots (for buses)
        for (int i = 21; i <= 25; i++) {
            ParkingSlot slot = new ParkingSlot.ParkingSlotBuilder(i, SlotType.BIG)
                    .withAvailability(true).build();
            floor1.addSlot(slot);
        }
        
        // Add more slots to floor 2
        for (int i = 26; i <= 50; i++) {
            SlotType slotType = i <= 35 ? SlotType.SMALL : (i <= 45 ? SlotType.MEDIUM : SlotType.BIG);
            ParkingSlot slot = new ParkingSlot.ParkingSlotBuilder(i, slotType)
                    .withAvailability(true).build();
            floor2.addSlot(slot);
        }
        
        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);
        
        System.out.println("Parking lot initialized with " + parkingLot.getTotalSlots() + " slots across 2 floors");
    }

    private static void enterParkingLot() throws ParkingSlotNotAvailableException {
        System.out.println("\n=== Enter Parking Lot ===");
        
        // Get vehicle number
        System.out.print("Enter vehicle number: ");
        String vehicleNumber = scanner.nextLine();
        
        // Get vehicle type
        System.out.println("Select vehicle type:");
        System.out.println("1. CYCLE");
        System.out.println("2. BIKE");
        System.out.println("3. CAR");
        System.out.println("4. BUS");
        System.out.print("Enter choice: ");
        
        int typeChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        VehicleType vehicleType = VehicleType.values()[typeChoice - 1];
        
        // Ask for services
        System.out.println("\nDo you need any additional services?");
        System.out.println("1. No additional services");
        System.out.println("2. Charging service (for electric vehicles)");
        System.out.println("3. Cleaning service");
        System.out.println("4. Both charging and cleaning services");
        System.out.print("Enter choice: ");
        
        int serviceChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        // Create vehicle with decorators based on service choice
        Vehicle vehicle = new Vehicle(vehicleNumber, vehicleType);
        if (serviceChoice == 2 || serviceChoice == 4) {
            vehicle = new ElectricVehicleDecorator(vehicle);
        }
        
        // Park the vehicle
        Ticket ticket = parkingLot.parkVehicle(vehicle);
        
        // Display entry ticket
        System.out.println("\n=== ENTRY TICKET ===");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Vehicle Number: " + vehicle.getVehicleNumber());
        System.out.println("Vehicle Type: " + vehicle.getType());
        System.out.println("Slot Number: " + ticket.getSlot().getSlotId());
        System.out.println("Entry Time: " + ticket.getEntryTime());
        System.out.println("Services: " + getServicesDescription(serviceChoice));
        System.out.println("========================\n");
    }

    private static void exitParkingLot() {
        System.out.println("\n=== Exit Parking Lot ===");
        System.out.print("Enter ticket ID: ");
        String ticketId = scanner.nextLine();
        
        // Get parking duration
        System.out.print("Enter parking duration in hours: ");
        double hours = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        // Calculate and display exit ticket
        double cost = parkingLot.calculateCost(ticketId, hours);
        
        System.out.println("\n=== EXIT TICKET ===");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Parking Duration: " + hours + " hours");
        System.out.println("Total Cost: $" + String.format("%.2f", cost));
        System.out.println("Exit Time: " + LocalDateTime.now());
        System.out.println("========================\n");
        
        // Free up the slot
        parkingLot.exitVehicle(ticketId);
    }

    private static void viewParkingStatus() {
        System.out.println("\n=== Parking Status ===");
        System.out.println("Total Slots: " + parkingLot.getTotalSlots());
        System.out.println("Available Slots: " + parkingLot.getAvailableSlots());
        System.out.println("Occupied Slots: " + parkingLot.getOccupiedSlots());
        
        System.out.println("\nFloor-wise Status:");
        for (ParkingFloor floor : parkingLot.getFloors()) {
            System.out.println("Floor " + floor.getFloorNumber() + 
                             ": " + floor.getAvailableSlotCount() + "/" + 
                             floor.getTotalSlots() + " slots available");
        }
    }

    private static String getServicesDescription(int serviceChoice) {
        switch (serviceChoice) {
            case 1: return "None";
            case 2: return "Charging Service";
            case 3: return "Cleaning Service";
            case 4: return "Charging + Cleaning Services";
            default: return "None";
        }
    }
}
