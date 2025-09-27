package decorators;

import models.Vehicle;

public class ElectricVehicleDecorator extends VehicleDecorator {
    private boolean needsCharging;
    private double batteryLevel;

    public ElectricVehicleDecorator(Vehicle vehicle) {
        super(vehicle);
        this.needsCharging = true;
        this.batteryLevel = 100.0; // Assume full battery initially
    }

    public boolean needsCharging() {
        return needsCharging;
    }

    public void setNeedsCharging(boolean needsCharging) {
        this.needsCharging = needsCharging;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(double batteryLevel) {
        this.batteryLevel = batteryLevel;
    }
}
