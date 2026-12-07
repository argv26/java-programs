package Service;

import Data.Order;
import Data.Stock;
import Data.TradingAccount;
import Enum.OrderStatus;
import Enum.OrderType;
import Handler.BuyOrderHandler;
import Handler.OrderHandler;
import Handler.SellOrderHandler;
import Repository.OrderBook;
import Repository.StockMarket;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class TradeService {

    private final StockMarket stockMarket;
    private final OrderBook orderBook;
    private final Map<OrderType, OrderHandler> handlers;

    public TradeService(StockMarket stockMarket, OrderBook orderBook) {
        this(stockMarket, orderBook, List.of(new BuyOrderHandler(), new SellOrderHandler()));
    }

    public TradeService(StockMarket stockMarket, OrderBook orderBook, List<OrderHandler> handlerList) {
        this.stockMarket = stockMarket;
        this.orderBook = orderBook;
        this.handlers = new EnumMap<>(OrderType.class);
        for (OrderHandler handler : handlerList) {
            this.handlers.put(handler.getOrderType(), handler);
        }
    }

    public Order createOrder(TradingAccount tradingAccount, String stockSymbol, int quantity, OrderType orderType) {
        if (tradingAccount == null) {
            throw new IllegalArgumentException("Trading account must not be null.");
        }
        if (stockSymbol == null || stockSymbol.isBlank()) {
            throw new IllegalArgumentException("Stock symbol must not be blank.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        if (orderType == null) {
            throw new IllegalArgumentException("Order type must not be null.");
        }

        Stock stock = stockMarket.getStock(stockSymbol);
        if (stock == null) {
            throw new IllegalArgumentException("Stock not found: " + stockSymbol);
        }

        OrderHandler handler = getHandler(orderType);
        handler.validate(tradingAccount, stock, quantity);

        Order order = new Order(stock, quantity, orderType, tradingAccount);
        orderBook.addOrder(order);
        return order;
    }

    public void executeTrade(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order must not be null.");
        }
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException("Only PENDING orders can be executed. Current status: " + order.getStatus());
        }

        OrderHandler handler = getHandler(order.getOrderType());
        Stock stock = order.getStock();

        handler.execute(order.getTradingAccount(), stock, order.getQuantity());
        order.setStatus(OrderStatus.FILLED);
        handler.updatePrice(stock, order.getQuantity());
    }

    private OrderHandler getHandler(OrderType orderType) {
        OrderHandler handler = handlers.get(orderType);
        if (handler == null) {
            throw new UnsupportedOperationException("No handler registered for order type: " + orderType);
        }
        return handler;
    }
}
