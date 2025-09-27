package decorators;

import models.ParkingSlot;
import models.Vehicle;
import exceptions.ParkingSlotNotAvailableException;

public class ChargingDecorator extends ParkingSlotDecorator {
    private boolean hasChargingStation;
    private double chargingRate;

    public ChargingDecorator(ParkingSlot parkingSlot, double chargingRate) {
        super(parkingSlot);
        this.hasChargingStation = true;
        this.chargingRate = chargingRate;
    }

    @Override
    public void park(Vehicle vehicle) throws ParkingSlotNotAvailableException {
        parkingSlot.park(vehicle);
        if (hasChargingStation) {
            System.out.println("Vehicle " + vehicle.getVehicleNumber() + " is connected to charging station");
        }
    }

    @Override
    public void vacate() {
        parkingSlot.vacate();
        System.out.println("Charging station disconnected");
    }

    @Override
    public boolean isAvailable() {
        return parkingSlot.isAvailable();
    }

    @Override
    public int getSlotId() {
        return parkingSlot.getSlotId();
    }

    @Override
    public models.SlotType getSlotType() {
        return parkingSlot.getSlotType();
    }

    @Override
    public Vehicle getCurrentVehicle() {
        return parkingSlot.getCurrentVehicle();
    }

    public boolean hasChargingStation() {
        return hasChargingStation;
    }

    public double getChargingRate() {
        return chargingRate;
    }
}
