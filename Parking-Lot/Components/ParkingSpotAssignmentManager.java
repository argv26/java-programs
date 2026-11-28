package Components;

import java.util.Optional;

import Data.Ticket;
import Data.Vehicle;

public class ParkingSpotAssignmentManager {
    ParkingLot parkingLot;

    public ParkingSpotAssignmentManager(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }


    public synchronized Optional<Ticket> assignSpot(Vehicle vehicle) {
        Optional<ParkingSpot> spotOpt = parkingLot.getParkingSpots().stream()
            .filter(spot -> !spot.isOccupied())
            .filter(spot -> spot.getSpotType() == vehicle.getVehicleType())
            .findFirst();

        if (spotOpt.isEmpty()) {
            System.out.println("No available parking spot for vehicle type: " + vehicle.getVehicleType());
            return Optional.empty();
        }

        ParkingSpot spot = spotOpt.get();
        spot.parkVehicle(vehicle);
        System.out.println("Parked " + vehicle.getRegistrationNumber() + " at spot " + spot.getSpotIdentifier());

        Ticket ticket = new Ticket(vehicle, spot);
        return Optional.of(ticket);
    }
}