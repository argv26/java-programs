package Service;

import Repository.StockMarket;
import Repository.OrderBook;
import Data.Order;
import Data.Stock;
import Data.TradingAccount;
import Enum.OrderType;

public class TradeService {

    private final StockMarket stockMarket;
    private final OrderBook orderBook;

    public TradeService(StockMarket stockMarket, OrderBook orderBook) {
        this.stockMarket = stockMarket;
        this.orderBook = orderBook;
    }

    public void createOrder(TradingAccount tradingAccount, String stockSymbol, int quantity, String orderType) {
        Stock stock = stockMarket.getStock(stockSymbol);
        if (stock != null) {
            if (orderType.equalsIgnoreCase("BUY")) {
                if (tradingAccount.getBalance() < stock.getPrice() * quantity) {
                    System.out.println("Insufficient balance to place the buy order.");
                    return;
                }
                if (tradingAccount.getHoldings(stockSymbol) < quantity) {
                    System.out.println("Insufficient stock holdings to place the sell order.");
                    return;
                }
                Order order = new Order(stock, quantity, OrderType.BUY, tradingAccount);
                orderBook.addOrder(order);
                System.out.println("Buy order created: " + order);
            } else if (orderType.equalsIgnoreCase("SELL")) {
                Order order = new Order(stock, quantity, OrderType.SELL, tradingAccount);
                orderBook.addOrder(order);
                System.out.println("Sell order created: " + order);
            } else {
                System.out.println("Invalid order type: " + orderType);
            }
        } else {
            System.out.println("Stock not found: " + stockSymbol);
        }
    }

    public void executeTrade(Order order) {
        
    }
    
}
