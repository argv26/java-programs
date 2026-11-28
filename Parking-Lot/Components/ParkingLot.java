package Components;

import java.util.ArrayList;
import java.util.List;


public class ParkingLot {
    private List<ParkingSpot> parkingSpots;

    public ParkingLot() {
        this.parkingSpots = new ArrayList<>();
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void addParkingSpot(ParkingSpot parkingSpot) {
        if (parkingSpots == null) {
            parkingSpots = new ArrayList<>();
        }
        parkingSpots.add(parkingSpot);
    }

    boolean removeParkingSpot(ParkingSpot parkingSpot) {
        if (parkingSpots != null && parkingSpots.contains(parkingSpot)) {
            parkingSpots.remove(parkingSpot);
            return true;
        }
        return false;
    }

}