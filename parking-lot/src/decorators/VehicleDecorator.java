package decorators;

import models.*;

public abstract class VehicleDecorator extends Vehicle {
    protected Vehicle vehicle;

    public VehicleDecorator(Vehicle vehicle) {
        super(vehicle.getVehicleNumber(), vehicle.getType());
        this.vehicle = vehicle;
    }

    @Override
    public String getVehicleNumber() {
        return vehicle.getVehicleNumber();
    }

    @Override
    public VehicleType getType() {
        return vehicle.getType();
    }
}
