package stratergy;

import models.ParkingSlot;
import models.Vehicle;
import models.SlotType;
import java.util.List;

public class FirstAvailableSlotStrategy implements SlotAllocationStratergy {

    @Override
    public ParkingSlot allocateSlot(List<ParkingSlot> availableSlots, Vehicle vehicle, SlotType requiredSlotType) {
        return availableSlots.stream()
                .filter(slot -> slot.getSlotType() == requiredSlotType && slot.isAvailable())
                .findFirst()
                .orElse(null);
    }
}
