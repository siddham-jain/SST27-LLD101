package exceptions;

public class ParkingSlotNotAvailableException extends Exception{
    public ParkingSlotNotAvailableException(){
        super("Parking slot is not available!");
    }
    
    public ParkingSlotNotAvailableException(String message) {
        super(message);
    }
}
