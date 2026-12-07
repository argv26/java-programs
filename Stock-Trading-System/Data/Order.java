package Data;

import Enum.OrderType;
import java.util.UUID;
import Enum.OrderStatus;

public class Order {
    private final UUID orderId;
    private final Stock stock;
    private int quantity;
    private OrderType orderType;
    private TradingAccount tradingAccount;
    private OrderStatus orderStatus;

    public Order(UUID orderId, Stock stock, int quantity, OrderType orderType, TradingAccount tradingAccount) {
        this.orderId = orderId;
        this.stock = stock;
        this.orderStatus = OrderStatus.PENDING;
        this.quantity = quantity;
        this.orderType = orderType;
        this.tradingAccount = tradingAccount;
    }

    public UUID getOrderId() {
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
}
