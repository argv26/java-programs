package Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import Data.Stock;


public class StockMarket {

    Map<UUID, Stock> stocks;

    public StockMarket() {
        this.stocks = new HashMap<>();
    }

    public Stock getStockById(String stockId) {
        return stocks.get(UUID.fromString(stockId));
    }

    public Stock getStock(String stockSymbol) {
        for (Stock stock : stocks.values()) {
            if (stock.getSymbol().equalsIgnoreCase(stockSymbol)) {
                return stock;
            }
        }
        return null;
    }

    public Map<UUID, Stock> getStocks() {
        return stocks;
    }

    public void addStock(Stock stock) {
        stocks.put(stock.getId(), stock);
    }
    
}