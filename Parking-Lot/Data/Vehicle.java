package Data;
import Enums.VehicleType;

public class Vehicle {
    String registrationNumber;
    VehicleType vehicleType;
    Ticket ticket;

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
        return registrationNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public VehicleType setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
        return vehicleType;
    }

}