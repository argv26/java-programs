package Data;

import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;

public class Stock {
    private UUID id;
    private String symbol;
    private String name;
    private volatile double price;
    private final ReentrantLock tradeLock = new ReentrantLock(true);

    public Stock(String symbol, String name, double price) {
        this.id = UUID.randomUUID();
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }

    public UUID getId() {
        return id;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public synchronized void setPrice(double price) {
        this.price = price;
    }

    public synchronized void applyPriceImpact(double rate, int quantity, boolean isBuy) {
        if (isBuy) {
            this.price = this.price * (1 + rate * quantity);
        } else {
            this.price = Math.max(0.01, this.price * (1 - rate * quantity));
        }
    }

    public ReentrantLock getTradeLock() {
        return tradeLock;
    }
}
