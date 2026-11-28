import Components.*;
import Data.*;
import Enums.VehicleType;
import Strategies.StandardPricing;
import java.util.Optional;

public class ParkingLotApplication {
    public static void main(String[] args) {
        System.out.println("Welcome to parking lot system !");

        // 1. Setup ParkingLot & Managers
        ParkingLot parkingLot = new ParkingLot();
        parkingLot.addParkingSpot(new ParkingSpot("C1", 1, VehicleType.CAR));
        parkingLot.addParkingSpot(new ParkingSpot("M1", 1, VehicleType.MOTORCYCLE));

        ParkingSpotAssignmentManager assignmentManager = new ParkingSpotAssignmentManager(parkingLot);
        PaymentManager paymentManager = new PaymentManager(new StandardPricing());
        ExitManager exitManager = new ExitManager();

        // 2. Vehicle arrives & gets a Ticket
        Vehicle car = new Vehicle();
        car.setRegistrationNumber("AP39J9755");
        car.setVehicleType(VehicleType.CAR);

        Optional<Ticket> ticketOpt = assignmentManager.assignSpot(car);

        // 3. Vehicle exits -> Pay -> Free spot
        if (ticketOpt.isPresent()) {
            Ticket ticket = ticketOpt.get();
            if (paymentManager.processPayment(ticket)) {
                boolean freed = exitManager.freeParkingSpot(ticket);
                System.out.println("Spot freed: " + freed);
            }
        }
    }
}