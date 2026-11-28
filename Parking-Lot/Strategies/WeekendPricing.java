package Strategies;

import Enums.VehicleType;
import Interfaces.PricingStrategy;

public class WeekendPricing implements PricingStrategy {
    @Override
    public double calculatePrice(double hoursParked, VehicleType vehicleType) {
        double baseRate = 20.0; // Base rate for weekend pricing
        double vehicleMultiplier = 1.0;

        switch (vehicleType) {
            case MOTORCYCLE:
                vehicleMultiplier = 0.5;
                break;
            case CAR:
                vehicleMultiplier = 1.0;
                break;
            case TRUCK:
                vehicleMultiplier = 1.5;
                break;
        }

        return baseRate * hoursParked * vehicleMultiplier;
    }
    
}
