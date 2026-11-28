package Components;

import Data.Ticket; 
import Enums.PaymentStatus;

public class ExitManager {
    ParkingLot parkingLot;

    public boolean freeParkingSpot(Ticket ticket) {
        if (ticket.getPaymentStatus() != PaymentStatus.PAID) {
            return false;
        }
        ParkingSpot parkingSpot = ticket.getParkingSpot();
        parkingSpot.removeVehicle();
        ticket.setexitTime(java.time.LocalDateTime.now());
        
        return true;
    }
}
