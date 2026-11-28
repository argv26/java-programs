package Components;

import java.time.LocalDateTime;
import java.time.Duration;

import Data.Ticket;
import Interfaces.PricingStrategy;
import Interfaces.PaymentMethod;
import Enums.PaymentStatus;
import java.util.Scanner;
import Strategies.CardPayment;
import Strategies.UPIPayment;


public class PaymentManager {
    
    PricingStrategy pricingStrategy;
    PaymentMethod paymentMethod;

    public PaymentManager(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    private double calculatePrice(Ticket ticket, PricingStrategy pricingStrategy) {
        double hoursParked = Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toMinutes() / 60.0;
        return pricingStrategy.calculatePrice(hoursParked, ticket.getVehicle().getVehicleType());
    }

    public boolean processPayment(Ticket ticket) {
        double amount = calculatePrice(ticket,pricingStrategy);
        // Assuming you have a PaymentMethod implementation

        System.out.println("Please select a payment method: 1. Card 2. UPI");

        try (Scanner scanner = new Scanner(System.in)) {
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    paymentMethod = new CardPayment();
                    break;
                case 2:
                    paymentMethod = new UPIPayment();
                    break;
                default:
                    System.out.println("Invalid choice. Payment failed.");
                    return false;
            }
        }
        
        if(paymentMethod.pay(amount)) {
            System.out.println("Payment of amount " + amount + " processed successfully.");
            ticket.setPaymentStatus(PaymentStatus.PAID);
            return true;
        } else {
            System.out.println("Payment of amount " + amount + " failed.");
            return false;
        }
    }
}
