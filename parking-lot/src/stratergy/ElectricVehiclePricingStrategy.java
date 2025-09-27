package stratergy;

import models.ParkingSlot;
import models.Vehicle;
import decorators.ElectricVehicleDecorator;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ElectricVehiclePricingStrategy implements PricingStratergy {
    private final PricingStratergy baseStrategy;
    private final double chargingRatePerHour;

    public ElectricVehiclePricingStrategy(PricingStratergy baseStrategy, double chargingRatePerHour) {
        this.baseStrategy = baseStrategy;
        this.chargingRatePerHour = chargingRatePerHour;
    }

    @Override
    public double calculatePrice(ParkingSlot slot, Vehicle vehicle, LocalDateTime entryTime, LocalDateTime exitTime) {
        double basePrice = baseStrategy.calculatePrice(slot, vehicle, entryTime, exitTime);
        
        // Check if vehicle is electric and needs charging
        if (vehicle instanceof ElectricVehicleDecorator) {
            ElectricVehicleDecorator electricVehicle = (ElectricVehicleDecorator) vehicle;
            if (electricVehicle.needsCharging()) {
                long hours = ChronoUnit.HOURS.between(entryTime, exitTime);
                if (hours == 0) hours = 1;
                
                double chargingCost = chargingRatePerHour * hours;
                return basePrice + chargingCost;
            }
        }
        
        return basePrice;
    }
}
