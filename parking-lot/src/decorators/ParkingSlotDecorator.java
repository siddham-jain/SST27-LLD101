package decorators;

import models.ParkingSlot;

public abstract class ParkingSlotDecorator {
    protected ParkingSlot parkingSlot;

    public ParkingSlotDecorator(ParkingSlot parkingSlot) {
        this.parkingSlot = parkingSlot;
    }

    public abstract void park(models.Vehicle vehicle) throws exceptions.ParkingSlotNotAvailableException;
    public abstract void vacate();
    public abstract boolean isAvailable();
    public abstract int getSlotId();
    public abstract models.SlotType getSlotType();
    public abstract models.Vehicle getCurrentVehicle();
}
