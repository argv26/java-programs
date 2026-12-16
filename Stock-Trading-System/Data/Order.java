package Data;

import Enum.OrderStatus;
import Enum.OrderType;
import java.util.concurrent.atomic.AtomicLong;

public class Order {
    private static final AtomicLong ID_GENERATOR = new AtomicLong(0);

    private final long orderId;
    private final Stock stock;
    private final int quantity;
    private final OrderType orderType;
    private final TradingAccount tradingAccount;
    private volatile OrderStatus orderStatus;

    public Order(Stock stock, int quantity, OrderType orderType, TradingAccount tradingAccount) {
        this.orderId = ID_GENERATOR.incrementAndGet();
        this.stock = stock;
        this.orderStatus = OrderStatus.PENDING;
        this.quantity = quantity;
        this.orderType = orderType;
        this.tradingAccount = tradingAccount;
    }

    public long getOrderId() {
        return orderId;
    }

    public Stock getStock() {
        return stock;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public TradingAccount getTradingAccount() {
        return tradingAccount;
    }

    public void setStatus(OrderStatus status) {
        this.orderStatus = status;
        return;
    }

    public OrderStatus getStatus() {
        return orderStatus;
    }
}
