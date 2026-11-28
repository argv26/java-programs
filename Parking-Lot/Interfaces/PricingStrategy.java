package Interfaces;

import Enums.VehicleType;

public interface PricingStrategy {
    double calculatePrice(double hoursParked, VehicleType vehicleType);
}
