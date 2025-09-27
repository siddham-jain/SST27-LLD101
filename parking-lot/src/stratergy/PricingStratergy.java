package stratergy;

import models.ParkingSlot;
import models.Vehicle;
import java.time.LocalDateTime;

public interface PricingStratergy {
    double calculatePrice(ParkingSlot slot, Vehicle vehicle, LocalDateTime entryTime, LocalDateTime exitTime);
}
