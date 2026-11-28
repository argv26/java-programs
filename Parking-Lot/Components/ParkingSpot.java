package Components;

import Data.Vehicle;
import Enums.VehicleType;


public class ParkingSpot {


    private String spotIdentifier;
    private Vehicle vehicle;
    private boolean isOccupied;
    private Integer floorNumber;
    private VehicleType spotType;

    public ParkingSpot(String spotIdentifier, Integer floorNumber, VehicleType spotType) {
        this.spotIdentifier = spotIdentifier;
        this.isOccupied = false;
        this.floorNumber = floorNumber;
        this.spotType = spotType;
    }

    public VehicleType getSpotType() {
        return spotType;
    }

    public Integer getFloorNumber() {
        return floorNumber;
    }

    public ParkingSpot() {
        this.isOccupied = false;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public String getSpotIdentifier() {
        return spotIdentifier;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void parkVehicle(Vehicle vehicle) {
        if (!isOccupied) {
            this.vehicle = vehicle;
            this.isOccupied = true;
        } else {
            System.out.println("Parking spot is already occupied.");
        }
    }

    public void removeVehicle() {
        if (isOccupied) {
            this.vehicle = null;
            this.isOccupied = false;
        } else {
            System.out.println("Parking spot is already empty.");
        }
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}