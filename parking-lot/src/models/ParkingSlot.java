package models;

import exceptions.*;

public class ParkingSlot {
    protected int slot_id;
    protected SlotType slotType;
    public boolean isAvailable;
    public Vehicle currentVehicle;

    public ParkingSlot(ParkingSlotBuilder b){
        this.slot_id = b.slot_id;
        this.slotType = b.slotType;
        this.isAvailable = b.isAvailable;
        this.currentVehicle = b.currentVehicle;
    }

    public static class ParkingSlotBuilder{
        int slot_id;
        SlotType slotType;
        boolean isAvailable;
        Vehicle currentVehicle;

        public ParkingSlotBuilder(int slot_id, SlotType slotType){
            this.slot_id = slot_id;
            this.slotType = slotType;
        }

        public ParkingSlotBuilder slot_id(int slot_id){
            this.slot_id = slot_id;
            return this;
        }

        public ParkingSlotBuilder slotType(SlotType st){
            this.slotType = st;
            return this;
        }

        public ParkingSlotBuilder withAvailability(boolean isAvailable){
            this.isAvailable = isAvailable;
            return this;
        }

        public ParkingSlotBuilder currenVehicle(Vehicle vehicle){
            this.currentVehicle = vehicle;
            return this;
        }

        public ParkingSlot build(){
            return new ParkingSlot(this);
        }
    }

    public void park(Vehicle v) throws ParkingSlotNotAvailableException{
        if(!isAvailable){
            throw new ParkingSlotNotAvailableException();
        }

        this.currentVehicle = v;
        this.isAvailable = false;

        System.out.print("Parking slot occupied by vehicle:" + this.currentVehicle.getVehicleNumber());
    }

    public void vacate(){
        this.isAvailable = true;
        this.currentVehicle = null;
        System.out.print("Parking slot available for parking");
    }

    // Getters
    public int getSlotId() {
        return slot_id;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setCurrentVehicle(Vehicle vehicle) {
        currentVehicle = vehicle;
    }
}
