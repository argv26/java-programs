package Data;


import java.util.HashMap;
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

    public synchronized double getBalance() {
        return balance;
    }

    public synchronized void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public synchronized boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public synchronized boolean debit(double amount) {
        return withdraw(amount);
    }

    public synchronized void credit(double amount) {
        deposit(amount);
    }

    public synchronized void addHolding(String stockSymbol, int quantity) {
        stockHoldings.put(stockSymbol, stockHoldings.getOrDefault(stockSymbol, 0) + quantity);
    }

    public synchronized boolean removeHolding(String stockSymbol, int quantity) {
        if (stockHoldings.containsKey(stockSymbol)) {
            int currentQuantity = stockHoldings.get(stockSymbol);
            if (currentQuantity >= quantity) {
                stockHoldings.put(stockSymbol, currentQuantity - quantity);
                if (stockHoldings.get(stockSymbol) == 0) {
                    stockHoldings.remove(stockSymbol);
                }
                return true;
            }
        }
        return false;
    }

    public synchronized void setHoldings(String stockSymbol, int quantity) {
        stockHoldings.put(stockSymbol, quantity);
    }

    public synchronized int getHoldings(String stockSymbol) {
        return stockHoldings.getOrDefault(stockSymbol, 0);
    }
}
