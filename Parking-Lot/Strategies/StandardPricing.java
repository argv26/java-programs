package Strategies;

import Enums.VehicleType;
import Interfaces.PricingStrategy;

public class StandardPricing implements PricingStrategy {
    @Override
    public double calculatePrice(double hoursParked, VehicleType vehicleType) {
        double baseRate = 10.0; // Base rate per hour
        double vehicleMultiplier = 1.0;

        switch (vehicleType) {
            case MOTORCYCLE:
                vehicleMultiplier = 0.5; // 50% of the base rate for motorcycles
                break;
            case CAR:
                vehicleMultiplier = 1.0; // Full base rate for cars
                break;
            case TRUCK:
                vehicleMultiplier = 2.0; // Double the base rate for trucks
                break;
        }

        return hoursParked * baseRate * vehicleMultiplier;
    }
    
}
