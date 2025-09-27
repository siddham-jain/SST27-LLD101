package decorators;

import models.ParkingSlot;
import models.Vehicle;
import exceptions.ParkingSlotNotAvailableException;

public class CleaningDecorator extends ParkingSlotDecorator {
    private boolean hasCleaningService;
    private double cleaningFee;

    public CleaningDecorator(ParkingSlot parkingSlot, double cleaningFee) {
        super(parkingSlot);
        this.hasCleaningService = true;
        this.cleaningFee = cleaningFee;
    }

    @Override
    public void park(Vehicle vehicle) throws ParkingSlotNotAvailableException {
        parkingSlot.park(vehicle);
        if (hasCleaningService) {
            System.out.println("Cleaning service activated for slot " + parkingSlot.getSlotId());
        }
    }

    @Override
    public void vacate() {
        parkingSlot.vacate();
        if (hasCleaningService) {
            System.out.println("Cleaning service completed for slot " + parkingSlot.getSlotId());
        }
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

    public boolean hasCleaningService() {
        return hasCleaningService;
    }

    public double getCleaningFee() {
        return cleaningFee;
    }
}
