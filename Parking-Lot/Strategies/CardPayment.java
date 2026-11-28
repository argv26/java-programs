package Strategies;

import Interfaces.PaymentMethod;

public class CardPayment implements PaymentMethod {
    @Override
    public boolean pay(double amount) {
        System.out.println("Processing card payment of amount: " + amount);
        return true; // Placeholder return value
    }
    
}
