package Handler;

import Data.Stock;
import Data.TradingAccount;
import Enum.OrderType;

/**
 * Defines validation, settlement, and market price impact for an order type.
 */
public interface OrderHandler {
    double PRICE_IMPACT_RATE = 0.005;

    OrderType getOrderType();

    void validate(TradingAccount account, Stock stock, int quantity);

    void execute(TradingAccount account, Stock stock, int quantity);

    void updatePrice(Stock stock, int quantity);
}
