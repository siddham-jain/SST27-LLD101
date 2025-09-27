package models;

import stratergy.PricingStratergy;
import stratergy.SlotAllocationStratergy;
import stratergy.ClosestSlotAllocationStrategy;
import stratergy.HourlyPricingStrategy;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingLot {
    private String parkingLotId;
    private String name;
    private List<ParkingFloor> floors;
    private Map<String, Ticket> activeTickets;
    private PricingStratergy pricingStrategy;
    private SlotAllocationStratergy allocationStrategy;
    private int totalSlots;
    private int availableSlots;

    public ParkingLot(String name) {
        this.parkingLotId = UUID.randomUUID().toString();
        this.name = name;
        this.floors = new ArrayList<>();
        this.activeTickets = new HashMap<>();
        this.pricingStrategy = new HourlyPricingStrategy(10.0); // Default $10/hour
        this.allocationStrategy = new ClosestSlotAllocationStrategy(1); // Default entrance gate 1
        this.totalSlots = 0;
        this.availableSlots = 0;
    }

    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
        totalSlots += floor.getTotalSlots();
        availableSlots += floor.getAvailableSlotCount();
    }

    public Ticket parkVehicle(Vehicle vehicle) throws exceptions.ParkingSlotNotAvailableException {
        SlotType requiredSlotType = getRequiredSlotType(vehicle);
        List<ParkingSlot> availableSlots = getAllAvailableSlotsByType(requiredSlotType);
        
        if (availableSlots.isEmpty()) {
            throw new exceptions.ParkingSlotNotAvailableException("No available slots for vehicle type: " + vehicle.getType());
        }

        ParkingSlot allocatedSlot = allocationStrategy.allocateSlot(availableSlots, vehicle, requiredSlotType);
        if (allocatedSlot == null) {
            throw new exceptions.ParkingSlotNotAvailableException("Failed to allocate slot");
        }

        allocatedSlot.park(vehicle);
        this.availableSlots--;

        String ticketId = generateTicketId();
        Ticket ticket = new Ticket(ticketId, vehicle, allocatedSlot);
        activeTickets.put(ticketId, ticket);

        System.out.println("Vehicle " + vehicle.getVehicleNumber() + " parked in slot " + 
                          allocatedSlot.getSlotId() + " on floor " + 
                          getFloorNumber(allocatedSlot) + ". Ticket ID: " + ticketId);
        
        return ticket;
    }

    public double exitVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid ticket ID: " + ticketId);
        }

        ticket.setExitTime(LocalDateTime.now());
        double price = pricingStrategy.calculatePrice(ticket.getSlot(), ticket.getVehicle(), 
                                                    ticket.getEntryTime(), ticket.getExitTime());
        ticket.setPrice(price);

        ticket.getSlot().vacate();
        this.availableSlots++;
        activeTickets.remove(ticketId);

        System.out.println("Vehicle " + ticket.getVehicle().getVehicleNumber() + 
                         " exited. Total cost: $" + String.format("%.2f", price));
        
        return price;
    }

    public void setPricingStrategy(PricingStratergy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public void setAllocationStrategy(SlotAllocationStratergy allocationStrategy) {
        this.allocationStrategy = allocationStrategy;
    }

    public List<ParkingSlot> getAllAvailableSlotsByType(SlotType slotType) {
        List<ParkingSlot> allAvailableSlots = new ArrayList<>();
        for (ParkingFloor floor : floors) {
            allAvailableSlots.addAll(floor.getAvailableSlotsByType(slotType));
        }
        return allAvailableSlots;
    }

    public int getTotalSlots() {
        return totalSlots;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public int getOccupiedSlots() {
        return totalSlots - availableSlots;
    }

    public List<ParkingFloor> getFloors() {
        return new ArrayList<>(floors);
    }

    public String getParkingLotId() {
        return parkingLotId;
    }

    public String getName() {
        return name;
    }

    public double calculateCost(String ticketId, double hours) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid ticket ID: " + ticketId);
        }

        // Create exit time based on entry time + hours
        LocalDateTime exitTime = ticket.getEntryTime().plusHours((long) hours);
        
        // Calculate price using current pricing strategy
        double price = pricingStrategy.calculatePrice(ticket.getSlot(), ticket.getVehicle(), 
                                                    ticket.getEntryTime(), exitTime);
        
        return price;
    }

    private SlotType getRequiredSlotType(Vehicle vehicle) {
        switch (vehicle.getType()) {
            case CYCLE:
                return SlotType.SMALL;
            case BIKE:
                return SlotType.SMALL;
            case CAR:
                return SlotType.MEDIUM;
            case BUS:
                return SlotType.BIG;
            default:
                return SlotType.MEDIUM;
        }
    }

    private int getFloorNumber(ParkingSlot slot) {
        for (ParkingFloor floor : floors) {
            if (floor.getSlotById(slot.getSlotId()) != null) {
                return floor.getFloorNumber();
            }
        }
        return -1;
    }

    private String generateTicketId() {
        return "TKT-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 1000);
    }
}
