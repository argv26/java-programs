package Data;

import java.util.UUID;

public class Stock {
    private UUID id;
    private String symbol;
    private String name;
    private double price;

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

    public void setPrice(double price) {
        this.price = price;
    }
}
