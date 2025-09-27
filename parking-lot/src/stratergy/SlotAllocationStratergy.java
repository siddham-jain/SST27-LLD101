package stratergy;

import models.ParkingSlot;
import models.Vehicle;
import models.SlotType;
import java.util.List;

public interface SlotAllocationStratergy {
    ParkingSlot allocateSlot(List<ParkingSlot> availableSlots, Vehicle vehicle, SlotType requiredSlotType);
}
