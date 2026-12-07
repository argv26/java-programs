package Repository;

import Enum.OrderStatus;
import Data.Order;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class OrderBook {
    private final Map<UUID, Order> orders;

    public OrderBook() {
        this.orders = new HashMap<>();
    }

    public void addOrder(Order order) {
        orders.put(order.getOrderId(), order);
    }

    public void updateOrderStatus(UUID orderId, OrderStatus status) {
        Order order = orders.get(orderId);
        if (order != null) {
            order.setStatus(status);
        }
    }

    public List<Order> getOrders() {
        return orders.values().stream().toList();
    }
    
}
