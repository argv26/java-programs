package Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TradingAccount {
    private final UUID Id;
    private final User user;
    private double balance;
    private List<Order> orders;
    private Map<String, Integer> stockHoldings;

    public TradingAccount(User user, double balance) {
        this.Id = UUID.randomUUID();
        this.user = user;
        this.balance = balance;
        this.orders = new ArrayList<>();
        this.stockHoldings = new HashMap<>();
    }

    public UUID getId() {
        return Id;
    }

    public User getUser() {
        return user;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public void setHoldings(String stockSymbol, int quantity) {
        stockHoldings.put(stockSymbol, quantity);
    }

    public int getHoldings(String stockSymbol) {
        return stockHoldings.getOrDefault(stockSymbol, 0);
    }
}
