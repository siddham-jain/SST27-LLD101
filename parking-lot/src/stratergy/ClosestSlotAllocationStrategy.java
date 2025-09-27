package stratergy;

import models.ParkingSlot;
import models.Vehicle;
import models.SlotType;
import java.util.List;
import java.util.Comparator;

public class ClosestSlotAllocationStrategy implements SlotAllocationStratergy {
    private final int entranceGate;

    public ClosestSlotAllocationStrategy(int entranceGate) {
        this.entranceGate = entranceGate;
    }

    @Override
    public ParkingSlot allocateSlot(List<ParkingSlot> availableSlots, Vehicle vehicle, SlotType requiredSlotType) {
        return availableSlots.stream()
                .filter(slot -> slot.getSlotType() == requiredSlotType && slot.isAvailable())
                .min(Comparator.comparingInt(this::calculateDistance))
                .orElse(null);
    }

    private int calculateDistance(ParkingSlot slot) {
        // Simple distance calculation based on slot ID and entrance gate
        // In a real implementation, this would use actual coordinates
        return Math.abs(slot.getSlotId() - entranceGate);
    }
}
