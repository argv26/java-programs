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
    private Map<String, Integer> stockHoldings;

    public TradingAccount(User user, double balance) {
        this.Id = UUID.randomUUID();
        this.user = user;
        this.balance = balance;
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

    public void debit(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public void credit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void addHolding(String stockSymbol, int quantity) {
        stockHoldings.put(stockSymbol, stockHoldings.getOrDefault(stockSymbol, 0) + quantity);
    }

    public void removeHolding(String stockSymbol, int quantity) {
        if (stockHoldings.containsKey(stockSymbol)) {
            int currentQuantity = stockHoldings.get(stockSymbol);
            if (currentQuantity >= quantity) {
                stockHoldings.put(stockSymbol, currentQuantity - quantity);
                if (stockHoldings.get(stockSymbol) == 0) {
                    stockHoldings.remove(stockSymbol);
                }
            }
        }
    }

    public void setHoldings(String stockSymbol, int quantity) {
        stockHoldings.put(stockSymbol, quantity);
    }

    public int getHoldings(String stockSymbol) {
        return stockHoldings.getOrDefault(stockSymbol, 0);
    }
}
