package stratergy;

import models.ParkingSlot;
import models.Vehicle;
import java.time.LocalDateTime;

public class FlatRatePricingStrategy implements PricingStratergy {
    private final double flatRate;

    public FlatRatePricingStrategy(double flatRate) {
        this.flatRate = flatRate;
    }

    @Override
    public double calculatePrice(ParkingSlot slot, Vehicle vehicle, LocalDateTime entryTime, LocalDateTime exitTime) {
        return flatRate;
    }
}
