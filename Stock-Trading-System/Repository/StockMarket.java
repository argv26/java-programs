package Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import Data.Stock;
import Data.TradingAccount;

public class StockMarket {

    Map<UUID, Stock> stocks;

    public StockMarket() {
        this.stocks = new HashMap<>();
    }

    public Stock getStockById(String stockId) {
        return stocks.get(UUID.fromString(stockId));
    }

    public Map<UUID, Stock> getStocks() {
        return stocks;
    }

    public void addStock(Stock stock) {
        stocks.put(stock.getId(), stock);
    }
    
}