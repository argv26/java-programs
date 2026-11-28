package Data;

import java.time.LocalDateTime;

import Components.ParkingSpot;
import Enums.PaymentStatus;

public class Ticket {
    Vehicle vehicle;
    LocalDateTime entryTime;
    ParkingSpot parkingSpot;
    LocalDateTime exitTime;
    PaymentStatus paymentstatus;

    public Ticket(Vehicle vehicle, ParkingSpot parkingSpot) {
        this.vehicle = vehicle;
        this.entryTime = LocalDateTime.now();
        this.parkingSpot = parkingSpot;
        this.paymentstatus = PaymentStatus.UNPAID;
    }
    public PaymentStatus getPaymentStatus() {
        return paymentstatus;
    }

    public void setexitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setPaymentStatus(PaymentStatus paymentstatus) {
        this.paymentstatus = paymentstatus;
    }
    
    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }
}
