package Handler;

import Data.Stock;
import Data.TradingAccount;
import Enum.OrderType;

/**
 * Handles validation, execution, and downward price impact for SELL orders.
 */
public class SellOrderHandler implements OrderHandler {
    private static final double MIN_STOCK_PRICE = 0.01;

    @Override
    public OrderType getOrderType() {
        return OrderType.SELL;
    }

    @Override
    public void validate(TradingAccount account, Stock stock, int quantity) {
        if (account.getHoldings(stock.getSymbol()) < quantity) {
            throw new IllegalStateException("Insufficient stock holdings to place the sell order.");
        }
    }

    @Override
    public void execute(TradingAccount account, Stock stock, int quantity) {
        double totalProceeds = stock.getPrice() * quantity;
        account.removeHolding(stock.getSymbol(), quantity);
        account.credit(totalProceeds);
    }

    @Override
    public void updatePrice(Stock stock, int quantity) {
        double currentPrice = stock.getPrice();
        double updatedPrice = currentPrice * (1 - PRICE_IMPACT_RATE * quantity);
        stock.setPrice(Math.max(MIN_STOCK_PRICE, updatedPrice));
    }
}
