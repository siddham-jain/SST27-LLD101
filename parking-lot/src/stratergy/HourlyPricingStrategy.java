package stratergy;

import models.ParkingSlot;
import models.Vehicle;
import models.SlotType;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class HourlyPricingStrategy implements PricingStratergy {
    private final double baseHourlyRate;
    private final double smallSlotMultiplier;
    private final double mediumSlotMultiplier;
    private final double bigSlotMultiplier;

    public HourlyPricingStrategy(double baseHourlyRate) {
        this.baseHourlyRate = baseHourlyRate;
        this.smallSlotMultiplier = 1.0;
        this.mediumSlotMultiplier = 1.5;
        this.bigSlotMultiplier = 2.0;
    }

    @Override
    public double calculatePrice(ParkingSlot slot, Vehicle vehicle, LocalDateTime entryTime, LocalDateTime exitTime) {
        long hours = ChronoUnit.HOURS.between(entryTime, exitTime);
        if (hours == 0) hours = 1; // Minimum 1 hour charge

        double multiplier = getSlotMultiplier(slot.getSlotType());
        return baseHourlyRate * hours * multiplier;
    }

    private double getSlotMultiplier(SlotType slotType) {
        switch (slotType) {
            case SMALL:
                return smallSlotMultiplier;
            case MEDIUM:
                return mediumSlotMultiplier;
            case BIG:
                return bigSlotMultiplier;
            default:
                return 1.0;
        }
    }
}
