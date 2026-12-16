package Handler;

import Data.Stock;
import Data.TradingAccount;
import Enum.OrderType;

/**
 * Handles validation, execution, and upward price impact for BUY orders.
 */
public class BuyOrderHandler implements OrderHandler {

    @Override
    public OrderType getOrderType() {
        return OrderType.BUY;
    }

    @Override
    public void validate(TradingAccount account, Stock stock, int quantity) {
        double totalCost = stock.getPrice() * quantity;
        if (account.getBalance() < totalCost) {
            throw new IllegalStateException("Insufficient balance to place the buy order.");
        }
    }

    @Override
    public void execute(TradingAccount account, Stock stock, int quantity) {
        double totalCost = stock.getPrice() * quantity;
        if (!account.debit(totalCost)) {
            throw new IllegalStateException("Insufficient balance to execute the buy order.");
        }
        account.addHolding(stock.getSymbol(), quantity);
    }

    @Override
    public void updatePrice(Stock stock, int quantity) {
        stock.applyPriceImpact(PRICE_IMPACT_RATE, quantity, true);
    }
}
