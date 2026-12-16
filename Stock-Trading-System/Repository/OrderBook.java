package Repository;

import Data.Order;
import Enum.OrderStatus;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class OrderBook {
    private final Map<Long, Order> orders;

    public OrderBook() {
        this.orders = new ConcurrentHashMap<>();
    }

    public void addOrder(Order order) {
        orders.put(order.getOrderId(), order);
    }

    public void updateOrderStatus(long orderId, OrderStatus status) {
        Order order = orders.get(orderId);
        if (order != null) {
            order.setStatus(status);
        }
    }

    public List<Order> getOrdersByUser(UUID userId) {
        return orders.values().stream()
                .filter(order -> order.getTradingAccount().getUser().getUserId().equals(userId))
                .toList();
    }

    public int getOrderCount() {
        return orders.size();
    }
}
