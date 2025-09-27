package models;

import java.util.List;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.Comparator;

public class ParkingFloor {
    private int floorNumber;
    private TreeSet<ParkingSlot> slotTree;
    private List<ParkingSlot> slots;

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        // TreeSet with custom comparator to sort by slot ID
        this.slotTree = new TreeSet<>(Comparator.comparingInt(ParkingSlot::getSlotId));
        this.slots = new ArrayList<>();
    }

    public void addSlot(ParkingSlot slot) {
        slots.add(slot);
        slotTree.add(slot);
    }

    public List<ParkingSlot> getAvailableSlots() {
        List<ParkingSlot> availableSlots = new ArrayList<>();
        for (ParkingSlot slot : slotTree) {
            if (slot.isAvailable()) {
                availableSlots.add(slot);
            }
        }
        return availableSlots;
    }

    public List<ParkingSlot> getAvailableSlotsByType(SlotType slotType) {
        List<ParkingSlot> availableSlots = new ArrayList<>();
        for (ParkingSlot slot : slotTree) {
            if (slot.getSlotType() == slotType && slot.isAvailable()) {
                availableSlots.add(slot);
            }
        }
        return availableSlots;
    }

    public ParkingSlot getSlotById(int slotId) {
        for (ParkingSlot slot : slotTree) {
            if (slot.getSlotId() == slotId) {
                return slot;
            }
        }
        return null;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingSlot> getAllSlots() {
        return new ArrayList<>(slots);
    }

    public int getTotalSlots() {
        return slots.size();
    }

    public int getAvailableSlotCount() {
        return getAvailableSlots().size();
    }
}
